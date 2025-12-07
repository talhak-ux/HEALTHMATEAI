package com.example.healthmateai.network;

import android.util.Log;

import androidx.annotation.NonNull;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.IOException;

import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;

public class AIClient {

    private static final String TAG = "AIClient";
    // IMPORTANT: Replace with your actual API Key. Do NOT hardcode it here in a real app.
    // Use BuildConfig or a secure storage mechanism.
    private static final String API_KEY = "YOUR_OPENAI_API_KEY_HERE";
    private static final String API_URL = "https://api.openai.com/v1/chat/completions";

    private final OkHttpClient client;
    private static final MediaType JSON = MediaType.get("application/json; charset=utf-8");

    public AIClient() {
        this.client = new OkHttpClient();
    }

    // 1. AN INTERFACE FOR ASYNCHRONOUS CALLBACKS
    // This allows the calling code (e.g., your Activity) to get the result without blocking.
    public interface AIResponseCallback {
        void onSuccess(String recommendation);
        void onFailure(String errorMessage);
    }

    // 2. ASYNCHRONOUS METHOD TO GET RECOMMENDATIONS
    public void getRecommendation(String userData, @NonNull AIResponseCallback callback) {
        if (API_KEY.equals("YOUR_OPENAI_API_KEY_HERE")) {
            Log.e(TAG, "API Key not set. Please replace 'YOUR_OPENAI_API_KEY_HERE'.");
            // Providing a default response for development/testing without a key.
            callback.onSuccess("Drink more water and do 30 mins of cardio today! (Dev response)");
            return;
        }

        // 3. BUILDING THE JSON BODY FOR THE API
        String jsonBody;
        try {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("model", "gpt-3.5-turbo"); // Or your preferred model

            JSONArray messagesArray = new JSONArray();
            JSONObject messageObject = new JSONObject();
            messageObject.put("role", "user");
            messageObject.put("content", "Based on this user data, give a health recommendation: " + userData);
            messagesArray.put(messageObject);

            jsonObject.put("messages", messagesArray);
            jsonObject.put("max_tokens", 60); // Limit the response length

            jsonBody = jsonObject.toString();
        } catch (Exception e) {
            Log.e(TAG, "Error creating JSON body", e);
            callback.onFailure("Error creating request: " + e.getMessage());
            return;
        }

        RequestBody body = RequestBody.create(jsonBody, JSON);

        Request request = new Request.Builder()
                .url(API_URL)
                .addHeader("Authorization", "Bearer " + API_KEY)
                .post(body)
                .build();

        // 4. MAKING THE ASYNCHRONOUS NETWORK CALL
        client.newCall(request).enqueue(new Callback() {
            @Override
            public void onFailure(@NonNull Call call, @NonNull IOException e) {
                Log.e(TAG, "API call failed", e);
                // Ensure callback is run on the UI thread if updating UI
                callback.onFailure("Network Error: " + e.getMessage());
            }

            @Override
            public void onResponse(@NonNull Call call, @NonNull Response response) throws IOException {
                if (!response.isSuccessful()) {
                    String errorBody = response.body() != null ? response.body().string() : "Unknown error";
                    Log.e(TAG, "API call unsuccessful: " + errorBody);
                    callback.onFailure("API Error: " + response.code() + " " + errorBody);
                    return;
                }

                try (Response r = response) { // Auto-closes the response body
                    String responseBody = r.body().string();
                    JSONObject jsonResponse = new JSONObject(responseBody);
                    String recommendation = jsonResponse.getJSONArray("choices")
                            .getJSONObject(0)
                            .getJSONObject("message")
                            .getString("content");

                    callback.onSuccess(recommendation.trim());
                } catch (Exception e) {
                    Log.e(TAG, "Error parsing JSON response", e);
                    callback.onFailure("Error parsing response: " + e.getMessage());
                }
            }
        });
    }
}
