package org.example;

import java.util.*;

public class BookMyStayApp {

    static List<String> bookings = new ArrayList<>();

    public static void main(String[] args) {

        initializeRooms();                 // UC1
        displayRooms();

        bookRoom("Room101");               // UC2
        bookRoom("Room102");

        cancelBooking("Room101");          // UC3
        searchBooking("Room102");          // UC4
        countBookings();                   // UC5

        sortBookings();                    // UC6
        reverseBookings();                 // UC7
        checkEmpty();                      // UC8
        getFirstAndLast();                 // UC9

        cloneBookings();                   // UC10
        clearBookings();                   // UC11

        initializeRooms();                 // Reinitialize
        bookRoom("Room201");

        convertToArray();                  // UC12
    }

    // ================= UC1 =================
    static void initializeRooms() {
        bookings.clear();
        System.out.println("\nRooms initialized");
    }

    static void displayRooms() {
        System.out.println("Bookings: " + bookings);
    }

    // ================= UC2 =================
    static void bookRoom(String room) {
        bookings.add(room);
        System.out.println("Booked: " + room);
    }

    // ================= UC3 =================
    static void cancelBooking(String room) {
        bookings.remove(room);
        System.out.println("Cancelled: " + room);
    }

    // ================= UC4 =================
    static void searchBooking(String room) {
        System.out.println("Search " + room + ": " + bookings.contains(room));
    }

    // ================= UC5 =================
    static void countBookings() {
        System.out.println("Total bookings: " + bookings.size());
    }

    // ================= UC6 =================
    static void sortBookings() {
        Collections.sort(bookings);
        System.out.println("Sorted: " + bookings);
    }

    // ================= UC7 =================
    static void reverseBookings() {
        Collections.reverse(bookings);
        System.out.println("Reversed: " + bookings);
    }

    // ================= UC8 =================
    static void checkEmpty() {
        System.out.println("Is Empty: " + bookings.isEmpty());
    }

    // ================= UC9 =================
    static void getFirstAndLast() {
        if (!bookings.isEmpty()) {
            System.out.println("First: " + bookings.get(0));
            System.out.println("Last: " + bookings.get(bookings.size() - 1));
        }
    }

    // ================= UC10 =================
    static void cloneBookings() {
        List<String> clone = new ArrayList<>(bookings);
        System.out.println("Clone: " + clone);
    }

    // ================= UC11 =================
    static void clearBookings() {
        bookings.clear();
        System.out.println("Cleared bookings");
    }

    // ================= UC12 =================
    static void convertToArray() {
        String[] arr = bookings.toArray(new String[0]);
        System.out.println("Array: " + Arrays.toString(arr));
    }
}
