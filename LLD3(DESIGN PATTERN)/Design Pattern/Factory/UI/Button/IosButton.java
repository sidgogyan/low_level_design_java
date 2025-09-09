package Factory.UI.Button;

public class IosButton implements Button{
    @Override
    public void getButtonInfo() {
        System.out.println("This is Ios button");
    }
}
