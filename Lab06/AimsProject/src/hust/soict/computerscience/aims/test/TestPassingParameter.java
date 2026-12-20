package hust.soict.computerscience.aims.test;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class TestPassingParameter {
    public static void main(String[] args) {
        DigitalVideoDisc jungleDVD =
                new DigitalVideoDisc("Jungle");

        DigitalVideoDisc cinderellaDVD =
                new DigitalVideoDisc("Cinderella");

        System.out.println(
                "jungle dvd title: " + jungleDVD.getTitle());

        System.out.println(
                "cinderella dvd title: " + cinderellaDVD.getTitle());

        swap(jungleDVD, cinderellaDVD);

        changeTitle(jungleDVD, cinderellaDVD.getTitle());

        System.out.println(
                "jungle dvd title: " + jungleDVD.getTitle());
    }

    public static void swap(
            DigitalVideoDisc dvd1, DigitalVideoDisc dvd2) {
        DigitalVideoDisc temp = dvd1;
        dvd1 = dvd2;
        dvd2 = temp;
    }

    public static void changeTitle(
            DigitalVideoDisc dvd, String title) {
        dvd.setTitle(title);
    }
}
