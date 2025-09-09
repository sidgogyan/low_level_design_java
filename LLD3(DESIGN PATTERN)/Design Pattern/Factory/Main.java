package Factory;

import Factory.UI.Button.AndroidButton;
import Factory.UI.Button.Button;
import Factory.UI.Button.IosButton;
import Factory.UI.Dropdown.Dropdown;
import Factory.UI.Flutter;
import Factory.UI.Menu.Menu;

public class Main {
    public static void main(String[] args) {



      String platform="Android";

      Flutter flutter=new Flutter();

      UIfactory uIfactory=flutter.getuiFactory(platform);

      uIfactory.getButton().getButtonInfo();
      uIfactory.getDropdown().getDropdownInfo();
      uIfactory.getMenu().getMenuInfo();



      //
//        Flutter flutter=new Flutter();
//
//        UIfactory uIfactory=flutter.createUIfactory(platform);
//
//        uIfactory.getButton().getButton();




    }
}
