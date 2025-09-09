package Factory;

import Factory.UI.Button.Button;
import Factory.UI.Button.IosButton;
import Factory.UI.Dropdown.Dropdown;
import Factory.UI.Dropdown.IosDropdown;
import Factory.UI.Menu.IosMenu;
import Factory.UI.Menu.Menu;

public class IosUiFactory implements UIfactory{
    @Override
    public Button getButton() {
        return new IosButton();
    }

    @Override
    public Dropdown getDropdown() {
        return new IosDropdown();
    }

    public Menu getMenu(){
        return new IosMenu();
    }
}
