package com.designwerk.LearnMaster;

import static androidx.test.espresso.Espresso.onView;
import static androidx.test.espresso.action.ViewActions.click;
import static androidx.test.espresso.matcher.ViewMatchers.withId;
import static androidx.test.espresso.intent.Intents.intended;
import static androidx.test.espresso.intent.matcher.IntentMatchers.hasComponent;

import androidx.test.core.app.ActivityScenario;
import androidx.test.espresso.intent.Intents;
import androidx.test.ext.junit.runners.AndroidJUnit4;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;

@RunWith(AndroidJUnit4.class)
public class MainActivityBackButtonTest {


    @Before
    public void setUp() {
        Intents.init();
    }

    @After
    public void tearDown() {
        Intents.release();
    }

    @Test
    public void backButtonNavigatesToMenu() {

        // MainActivity starten
        ActivityScenario.launch(MainActivity.class);

        // Auf den Back-Button klicken
        onView(withId(R.id.btn_back_to_menu)).perform(click());

        // Prüfen, ob MenuActivity gestartet wurde
        intended(hasComponent(MenuActivity.class.getName()));
    }

}
