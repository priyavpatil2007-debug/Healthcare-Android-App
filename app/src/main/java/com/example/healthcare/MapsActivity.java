package com.example.healthcare;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Bundle;

import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;

import com.google.android.gms.location.*;
import com.google.android.gms.maps.*;
import com.google.android.gms.maps.model.*;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class MapsActivity extends FragmentActivity implements OnMapReadyCallback {

    GoogleMap mMap;
    FusedLocationProviderClient fusedLocationProviderClient;

    double userLat, userLng;

    String API_KEY = "AIzaSyDcC9p-puyqfC3ZVBrY-nebE5rNfM20Kpk";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        fusedLocationProviderClient =
                LocationServices.getFusedLocationProviderClient(this);

        SupportMapFragment mapFragment =
                (SupportMapFragment) getSupportFragmentManager()
                        .findFragmentById(R.id.map);

        mapFragment.getMapAsync(this);
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {

        mMap = googleMap;

        getUserLocation();
    }

    private void getUserLocation() {

        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION}, 101);
            return;
        }

        mMap.setMyLocationEnabled(true);

        fusedLocationProviderClient.getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        userLat = location.getLatitude();
                        userLng = location.getLongitude();

                        LatLng myLocation = new LatLng(userLat, userLng);

                        mMap.clear();

                        // Blue marker for user
                        mMap.addMarker(new MarkerOptions()
                                .position(myLocation)
                                .title("Your Location")
                                .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_BLUE)));

                        mMap.moveCamera(CameraUpdateFactory.newLatLngZoom(myLocation, 14));

                        searchNearbyHospitals();
                    }
                });
    }

    private void searchNearbyHospitals() {

        String url =
                "https://maps.googleapis.com/maps/api/place/nearbysearch/json?"
                        + "location=" + userLat + "," + userLng
                        + "&radius=5000"
                        + "&type=hospital"
                        + "&key=" + API_KEY;

        new FetchHospitals().execute(url);
    }

    class FetchHospitals extends AsyncTask<String, Void, String> {

        @Override
        protected String doInBackground(String... urls) {

            try {

                URL url = new URL(urls[0]);
                HttpURLConnection conn = (HttpURLConnection) url.openConnection();
                conn.connect();

                InputStream is = conn.getInputStream();
                Scanner scanner = new Scanner(is);

                StringBuilder builder = new StringBuilder();

                while (scanner.hasNext()) {
                    builder.append(scanner.nextLine());
                }

                return builder.toString();

            } catch (Exception e) {
                e.printStackTrace();
            }

            return null;
        }

        @Override
        protected void onPostExecute(String result) {

            try {

                JSONObject jsonObject = new JSONObject(result);
                JSONArray hospitals = jsonObject.getJSONArray("results");

                for (int i = 0; i < hospitals.length(); i++) {

                    JSONObject hospital = hospitals.getJSONObject(i);

                    String name = hospital.getString("name");

                    JSONObject geometry = hospital.getJSONObject("geometry");
                    JSONObject location = geometry.getJSONObject("location");

                    double lat = location.getDouble("lat");
                    double lng = location.getDouble("lng");

                    float[] distanceResult = new float[1];

                    Location.distanceBetween(userLat, userLng, lat, lng, distanceResult);

                    double distance = distanceResult[0] / 1000;

                    LatLng hospitalLocation = new LatLng(lat, lng);

                    // Red marker for hospital
                    mMap.addMarker(new MarkerOptions()
                            .position(hospitalLocation)
                            .title(name)
                            .snippet("Distance: " + String.format("%.2f", distance) + " km")
                            .icon(BitmapDescriptorFactory.defaultMarker(BitmapDescriptorFactory.HUE_RED)));

                }

            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }
}