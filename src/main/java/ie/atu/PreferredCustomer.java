package ie.atu;

 public class PreferredCustomer extends Customer {
        private int loyaltyPoints;
        private double discountLevel;

     public PreferredCustomer() {
         super();
         this.loyaltyPoints = 0;
         this.discountLevel = 0.0;
     }

     public int getLoyaltyPoints() {
         return loyaltyPoints;
     }

     public void setLoyaltyPoints(int loyaltyPoints) {
         this.loyaltyPoints = loyaltyPoints;
     }

     public double getDiscountLevel() {
         return discountLevel;
     }

     public void setDiscountLevel(double discountLevel) {
         this.discountLevel = discountLevel;
     }

     private void updateDiscountLevel()
     {
         if(loyaltyPoints < 500)
         {
             discountLevel = 0.00;
         }
         else if (loyaltyPoints < 1000)
         {
             discountLevel = 0.05;
         }
         else if (loyaltyPoints < 1500 )
         {
             discountLevel = 0.06;
         }
         else if (loyaltyPoints < 2000)
         {
             discountLevel = 0.07;
         }
         else
         {
             discountLevel = 0.10;
         }
     }
     public void addLoyaltyPoints(int points) {
         this.loyaltyPoints += points;
         updateDiscountLevel();
     }
     @Override
     public String toString() {
         return super.toString()+
                 ", Loyalty Points = " + loyaltyPoints +
                 ", Discount Level = " + discountLevel;
     }
 }
