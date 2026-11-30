public class Pizza {
    private int price;
    private Boolean veg;
    private int extraChee = 100;
    private int extratoppings = 150;
    private int backPack = 10;
    private int basePizzaPrice=300;
    private boolean isExtraCheeseAddded=false;
    private boolean isExtraToppingsAdded=false;
    private boolean isTakeAway=false;
    public Pizza(Boolean veg) {
        this.veg = veg;
        if(this.veg){
            this.price = 300;
        }
        else{
            this.price = 400;
        }
        basePizzaPrice = this.price;
    }
    public void addExtraCheese(){
        isExtraCheeseAddded=true;
        this.price+=extraChee;
    }
    public void addExtraToppings(){
        isExtraToppingsAdded=true;
        this.price += extratoppings;
    }
    public void takeAway(){
        isTakeAway=true;
        this.price+=backPack;
    }
    public void getBill(){
        String bill = "";
        System.out.println("Pizza: "+basePizzaPrice);
        if(isExtraCheeseAddded){
            bill +="Extra Cheese Added: "+extraChee+ "\n";
        }
        if(isExtraToppingsAdded){
            bill +="Extra Toppings Added: "+extratoppings+ "\n";
        }
        if(isTakeAway){
            bill +="Take away: "+backPack+ "\n";
        }
        bill += "Bill: "+this.price + "\n";
        System.out.println(bill) ;
    }
}
