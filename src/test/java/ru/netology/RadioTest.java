package ru.netology;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.*;

class RadioTest {

    @Test
    void shouldIncreaseVolumeFromMiddle() {
        Radio radio = new Radio(0, 50);
        radio.increaseVolume();
        assertEquals(51, radio.getCurrentVolume());
    }

    @Test
    void shouldNotIncreaseVolumeAboveMax() {
        Radio radio = new Radio(0, 100);
        radio.increaseVolume();
        assertEquals(100, radio.getCurrentVolume());
    }

    @Test
    void shouldDecreaseVolumeFromMiddle() {
        Radio radio = new Radio(0, 50);
        radio.decreaseVolume();
        assertEquals(49, radio.getCurrentVolume());
    }

    @Test
    void shouldNotDecreaseVolumeBelowMin() {
        Radio radio = new Radio(0, 0);
        radio.decreaseVolume();
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void shouldSwitchToNextStation() {
        Radio radio = new Radio(5, 0);
        radio.next();
        assertEquals(6, radio.getCurrentStation());
    }

    @Test
    void shouldSwitchFromMaxToMinStation() {
        Radio radio = new Radio(9, 0);
        radio.next();
        assertEquals(0, radio.getCurrentStation());
    }

    @Test
    void shouldSwitchToPrevStation() {
        Radio radio = new Radio(5, 0);
        radio.prev();
        assertEquals(4, radio.getCurrentStation());
    }

    @Test
    void shouldSwitchFromMinToMaxStation() {
        Radio radio = new Radio(0, 0);
        radio.prev();
        assertEquals(9, radio.getCurrentStation());
    }

    @Test
    void shouldSetValidStation() {
        Radio radio = new Radio(0, 0);
        radio.setCurrentStation(7);
        assertEquals(7, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationAboveMax() {
        Radio radio = new Radio(5, 0);
        radio.setCurrentStation(10);
        assertEquals(5, radio.getCurrentStation());
    }

    @Test
    void shouldNotSetStationBelowMin() {
        Radio radio = new Radio(5, 0);
        radio.setCurrentStation(-1);
        assertEquals(5, radio.getCurrentStation());
    }

    @Test
    void constructorShouldSetInvalidVolumeToMinIfAboveMax() {
        Radio radio = new Radio(0, 101);
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void constructorShouldSetInvalidVolumeToMinIfBelowMin() {
        Radio radio = new Radio(0, -1);
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void constructorShouldSetValidVolume() {
        Radio radio = new Radio(0, 75);
        assertEquals(75, radio.getCurrentVolume());
    }

    @Test
    void constructorShouldSetMinValidVolume() {
        Radio radio = new Radio(0, 0);
        assertEquals(0, radio.getCurrentVolume());
    }

    @Test
    void constructorShouldSetMaxValidVolume() {
        Radio radio = new Radio(0, 100);
        assertEquals(100, radio.getCurrentVolume());
    }
}