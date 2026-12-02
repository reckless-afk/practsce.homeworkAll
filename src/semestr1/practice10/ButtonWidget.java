package semestr1.practice10;

public class ButtonWidget extends UiWidget {
    String label;
    public ButtonWidget(String id, int width, int height, String label) {
        super(id, width, height);
    }
    @Override
    public String renderHtml(){
        return "<button id='" + id + "' style='width:" + width +
                "px; height:" + height + "px;'>" + label + "</button>";
    }


}
