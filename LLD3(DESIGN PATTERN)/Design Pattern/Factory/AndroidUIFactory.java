package Factory;

import Factory.UI.Button.AndroidButton;
import Factory.UI.Button.Button;
import Factory.UI.Dropdown.AndroidDropdown;
import Factory.UI.Dropdown.Dropdown;
import Factory.UI.Menu.AndroidMenu;
import Factory.UI.Menu.Menu;

public class AndroidUIFactory implements UIfactory{

    @Override
    public Button getButton() {
        return new AndroidButton();
    }

    @Override
    public Dropdown getDropdown() {

        return new AndroidDropdown();

    }

    @Override
    public Menu getMenu() {
        return new AndroidMenu();
    }
}
