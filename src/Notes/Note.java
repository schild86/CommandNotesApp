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

        //if the file already exists then read the current info from it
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

                //can be improved to throw specific exception
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    //all methods about title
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

    //all methods about content
    public String getContent() {
        return content;
    }
    //set is to replace content, add is to append content
    public void setContent(String content) {
        this.content = content;
        this.updateFile();
    }

    public void setContent(String[] content){
        this.content=arrToStr(content);
        this.updateFile();
    }

    public void addContent(String content){
        //if currently no content just replace, else concatenate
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
    //use Markdown syntax to add a link to another note
    public void linkNote(String name){
        this.addContent("["+name+"](./"+ name+".md)");
    }
    //convert an entered array of strings to a single string
    public String arrToStr(String[] as) {
        return String.join(" ", as).trim();
    }
    //update current note with most recent title and content
    public void updateFile(){
        try{
            //chose file to write to (same as current file)
            FileWriter w = new FileWriter(this.getName());
            //use # to establish title in Markdown
            String wantToWrite = "# "+title+"\n"+content;
            w.write(wantToWrite);
            w.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
