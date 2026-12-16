package ex2_2_2;

import java.util.List;

public class Demo {
    public static void main(String [] args){
        Product apple = new Product("apple", Color.GREEN, Size.SMALL);
        Product tree = new Product("tree", Color.GREEN, Size.LARGE);
        Product house = new Product("house", Color.BLUE, Size.LARGE);

        List<Product> products = List.of(apple,tree,house);

        ProductFilter filter = new ProductFilter();
        System.out.println("Green products : ");
        filter.filterByColor(products, Color.GREEN).forEach(product-> System.out.println(" - "+ product.name + " is green"));
    }
}
