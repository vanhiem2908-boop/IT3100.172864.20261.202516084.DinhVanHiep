package hust.soict.computerscience.aims.cart;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();
        DigitalVideoDisc dvd = new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95);
        Book book = new Book("Java Programming", "Education", 15.0f);

        cart.addMedia(dvd);
        cart.addMedia(book);
        cart.addMedia(dvd);
        cart.printCart();

        cart.sortByTitle();
        cart.printCart();

        cart.removeMedia(book);
        cart.printCart();
    }
}
