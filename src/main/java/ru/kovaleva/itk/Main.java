package ru.kovaleva.itk;

public class Main {

    public static void main(String[] args) {

        UndoStringBuilder usb = new UndoStringBuilder("Undo", 5);

        System.out.println(usb);

        usb.append("ooo");
        System.out.println("append: " + usb);

        usb.insert(5, "?");
        System.out.println("insert: " + usb);

        usb.replace(6, 11, "!!!!!");
        System.out.println("replace: " + usb);

        usb.delete(5, 10);
        System.out.println("delete: " + usb);

        usb.undo();
        System.out.println("undo 1: " + usb);

        usb.undo();
        System.out.println("undo 2: " + usb);

        usb.undo();
        System.out.println("undo 3: " + usb);

        usb.undo();
        System.out.println("undo 4: " + usb);
    }
}
