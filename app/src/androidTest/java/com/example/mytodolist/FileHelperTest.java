package com.example.mytodolist;

import static org.junit.Assert.*;

import android.content.Context;
import androidx.test.core.app.ApplicationProvider;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

public class FileHelperTest {
    private Context context;

    @Before
    public void setup() {
        context = ApplicationProvider.getApplicationContext();
    }

    @Test
    public void testWriteAndReadData() {
        ArrayList<String> list = new ArrayList<>();
        list.add("Buy Milk");
        list.add("Call Mom");

        FileHelper.writeData(list, context);
        ArrayList<String> result = FileHelper.readData(context);

        assertEquals(2, result.size());
        assertEquals("Buy Milk", result.get(0));
        assertEquals("Call Mom", result.get(1));
    }

    @Test
    public void testEmptyList() {
        ArrayList<String> empty = new ArrayList<>();
        FileHelper.writeData(empty, context);
        ArrayList<String> result = FileHelper.readData(context);
        assertTrue(result.isEmpty());
    }
}
