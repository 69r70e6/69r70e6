package com.example.myapp;

import android.os.Build;
import android.widget.TextView;
import androidx.test.core.app.ActivityScenario;
import androidx.test.ext.junit.runners.AndroidJUnit4;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.annotation.Config;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

@RunWith(AndroidJUnit4.class)
@Config(sdk = 34)
public class MainActivityTest {

    @Test
    public void testHelloWorldIsDisplayed() {
        try (ActivityScenario<MainActivity> scenario = ActivityScenario.launch(MainActivity.class)) {
            scenario.onActivity(activity -> {
                android.view.ViewGroup root = activity.findViewById(android.R.id.content);
                assertNotNull("Root view should not be null", root);

                boolean found = false;
                java.util.Queue<android.view.View> queue = new java.util.LinkedList<>();
                queue.add(root);

                while(!queue.isEmpty()) {
                    android.view.View v = queue.poll();
                    if (v instanceof TextView) {
                        String text = ((TextView) v).getText().toString();
                        if ("Hello World!".equals(text)) {
                            found = true;
                            break;
                        }
                    }
                    if (v instanceof android.view.ViewGroup) {
                        android.view.ViewGroup vg = (android.view.ViewGroup) v;
                        for(int i=0; i<vg.getChildCount(); i++) {
                            queue.add(vg.getChildAt(i));
                        }
                    }
                }

                assertTrue("Hello World! text should be displayed", found);
            });
        }
    }
}