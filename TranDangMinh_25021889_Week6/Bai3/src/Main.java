interface Button{
    void render();
}
interface Checkbox{
    void render();
}
interface UIFactory{
    Button createButton();
    Checkbox createCheckbox();
}

class WindowButton implements Button{
    @Override
    public void render() {
        System.out.println("Rendering Window button");
    }
}
class WindowCheckbox implements Checkbox{
    @Override
    public void render() {
        System.out.println("Rendering Window checkbox");
    }
}
class MacButton implements Button{
    @Override
    public void render() {
        System.out.println("Rendering Mac button");
    }
}
class MacCheckbox implements Checkbox{
    @Override
    public void render() {
        System.out.println("Rendering Mac checkbox");
    }
}
class WindowFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new WindowButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new WindowCheckbox();
    }
}
class MacFactory implements UIFactory{
    @Override
    public Button createButton() {
        return new MacButton();
    }

    @Override
    public Checkbox createCheckbox() {
        return new MacCheckbox();
    }
}

public class Main {
    public static void main(String[] args){
        String config  = "mac";
        UIFactory factory = null;
        if (config.equals("win")){
            factory = new WindowFactory();
        } else if (config.equals("mac")) {
            factory = new MacFactory();
        }
        Button button = factory.createButton();
        Checkbox checkbox = factory.createCheckbox();
        button.render();
        checkbox.render();
    }
}
