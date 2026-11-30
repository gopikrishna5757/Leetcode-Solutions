class Cashier {
    Map<Integer,Integer> map;
    int count,n,discount;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        int size=products.length;
        map= new HashMap<>();
        for(int i=0;i<size;i++){
            map.put(products[i],prices[i]);
        } 
        this.n=n;
        this.discount=discount;
        this.count=1;
    }
    
    public double getBill(int[] product, int[] amount) {
        int size = product.length;
        double sum=0;
        for(int i=0;i<size;i++){
           sum+=1D*map.get(product[i])*amount[i];
        }
        if((count%n)==0){
            sum=1D*sum*((100.0-discount)/100);
        }
        count++;
        return sum;
        
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */