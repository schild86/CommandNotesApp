package Notes;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Objects;
import java.util.Scanner;

public class Note extends File {
    private String title;
    private String content;

    public Note(String pathname) {
        super(pathname);
        this.title = "";
        this.content = "";

        if(this.exists()&& this.canRead()){
            try{
                Scanner s = new Scanner(this);
                if (s.hasNextLine()){
                    String title = s.nextLine();
                    if (title.startsWith("#")){
                        this.title= title.substring(1).trim();
                    }else{this.title= title.trim();}
                }
                while(s.hasNextLine()){
                    this.content = this.content +"\n"+s.nextLine();
                }
                this.content=this.content.trim();

            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
        this.updateFile();
    }

    public void setTitle(String[] title){
        this.title=arrToStr(title);
        this.updateFile();
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content;
        this.updateFile();
    }

    public void setContent(String[] content){
        this.content=arrToStr(content);
        this.updateFile();
    }



    public void addContent(String content){
        if (Objects.equals(this.content, "")){
            this.content = content;
        }else{
        this.content = this.content+ "\n"+content;}
        this.updateFile();
    }

    public void addContent(String[] content){
        String strCont = arrToStr(content);
        if (Objects.equals(this.content, "")){
            this.content = strCont;
        }else{
            this.content = this.content+ "\n"+strCont;}
        this.updateFile();
    }

    public String arrToStr(String[] as) {
        return String.join(" ", as).trim();
    }

    public void updateFile(){
        try{
            FileWriter w = new FileWriter(this.getName());
            String wantToWrite = "# "+title+"\n"+content;
            w.write(wantToWrite);
            w.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void linkNote(String name){
        this.addContent("["+name+"](./"+ name+".md)");
    }

}
