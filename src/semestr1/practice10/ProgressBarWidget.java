package semestr1.practice10;

public class ProgressBarWidget extends UiWidget{
    int progressPercent;
    public ProgressBarWidget(String id, int width, int height, int progressPercent){
        super(id, width, height);
        if(progressPercent > 100 || progressPercent < 0){
            throw new IllegalArgumentException("Ашипка");
        }
        this.progressPercent = progressPercent;
    }
    @Override
    public String  renderHtml(){
        return "<div id='" + id + "' style='width:" + width +
            "px; height:" + height + "px; background:lightgray;'>" +
            "<div style='width:" + progressPercent +
            "%; height:100%; background:green;'></div></div>";
    }
}
