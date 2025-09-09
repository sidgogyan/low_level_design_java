package Factory;

import Factory.UI.Button.AndroidButton;
import Factory.UI.Button.Button;
import Factory.UI.Button.IosButton;
import Factory.UI.Dropdown.AndroidDropdown;
import Factory.UI.Dropdown.Dropdown;
import Factory.UI.Dropdown.IosDropdown;
import Factory.UI.Menu.AndroidMenu;
import Factory.UI.Menu.IosMenu;
import Factory.UI.Menu.Menu;

public interface UIfactory {

    Button getButton();;

    Dropdown getDropdown();

    Menu getMenu();

}
