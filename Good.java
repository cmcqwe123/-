public class Good {
    private String id;
    private String name;
    private double price;
    private int count;
    public Good(){

    }
    public Good(String id,String name,double price,int count){
        this.id=id;
        this.name=name;
        this.price=price;
        this.count=count;
    }
    public void setName(String name){

        this.name=name;
    }
    public String getName(){

        return name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {

        this.id = id;
    }

    public double getPrice() {

        return price;
    }

    public void setPrice(double price) {

        this.price = price;
    }
    public void setCount(int count){

        this.count=count;
    }
    public int getCount(){

        return count;
    }
}
public class Goods {
    public static void main(String[] args){
    Good [] arr=new Good[3];
    Good g1=new Good("001","华为p70",7999.99,100);
    Good g2=new Good("002","苹果17promax",9999,1000);
    Good g3=new Good("003","vivoX100",6888.99,99);
    arr[0]=g1;
    arr[1]=g2;
    arr[2]=g3;
    for(int i=0;i<3;i++)
    {
        Good goods=arr[i];
        System.out.println(goods.getId()+","+goods.getName()+","+goods.getPrice()+","+goods.getCount());
    }
    }
}
