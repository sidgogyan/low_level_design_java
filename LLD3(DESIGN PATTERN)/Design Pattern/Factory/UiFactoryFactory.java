package Factory;

public class UiFactoryFactory {

    public static UIfactory getUifactory(String platform){
        if(platform.equals("Android")){
            return new AndroidUIFactory();
        }
        else if(platform.equals("Ios")){
            return new IosUiFactory();
        }
        else{
            return null;
        }

    }
}
