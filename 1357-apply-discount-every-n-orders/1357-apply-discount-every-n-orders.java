import java.util.*;

class Cashier {
    HashMap<Integer, Integer> map = new HashMap<>();
    int n, dis, cnt = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.dis = discount;

        for(int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        cnt++;
        double bill = 0;

        for(int i = 0; i < product.length; i++) {
            bill += map.get(product[i]) * amount[i];
        }

        if(cnt % n == 0) {
            bill = bill * (100 - dis) / 100.0;
        }

        return bill;
    }
}