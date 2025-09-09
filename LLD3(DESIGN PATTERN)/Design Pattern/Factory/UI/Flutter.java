package Factory.UI;

import Factory.AndroidUIFactory;
import Factory.IosUiFactory;
import Factory.UI.Button.AndroidButton;
import Factory.UI.Button.Button;
import Factory.UI.Button.IosButton;
import Factory.UI.Dropdown.Dropdown;
import Factory.UI.Menu.Menu;
import Factory.UIfactory;
import Factory.UiFactoryFactory;


public class Flutter {



  public UIfactory getuiFactory(String platform){
      return UiFactoryFactory.getUifactory(platform);

  }
}
