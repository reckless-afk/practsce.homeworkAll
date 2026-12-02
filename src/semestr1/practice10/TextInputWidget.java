package semestr1.practice10;

public class TextInputWidget extends UiWidget {
    String placeholder;
    public TextInputWidget(String id, int width, int height, String placeholder){
        super(id, width, height);
        this.placeholder = placeholder;
    }
    @Override
    public String renderHtml() {
        return "<input id='" + id + "' style='width:" + width +
                "px; height:" + height + "px;' placeholder='" + placeholder + "'>";
    }
}
