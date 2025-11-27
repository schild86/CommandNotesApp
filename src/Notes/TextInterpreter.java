package Notes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class TextInterpreter {

    public Note create(String[] l){
        if (l.length<2){
            System.out.println("create requires a note name");
            return null;
        }
        try{ String name = l[1]+".md";
            Note n = new Note(name);
            if(n.createNewFile()){
                System.out.println("note creation complete");
            }else{
                System.out.println("note already exists");
            }
            return n;
        } catch (IOException e) {
            System.out.println("Error creating file");
            return null;
        }
    }

    public Note open(String[] l){
        if(l.length<2){
            System.out.println("Select note to open");
            return null;
        }
        System.out.println("note opened");
        return new Note(l[1]+".md");
    }

    public void content(String[] l, Note currentNote){
        if(currentNote==null){
            System.out.println("Select note");
        }else if (l.length<2){
            System.out.println("content needs text to enter");
        }else{
            String[] content = Arrays.copyOfRange(l, 1, l.length) ;
            currentNote.addContent(content);
            currentNote.updateFile();
            System.out.println("Content updated");
        }
    }


    public void title(String[] l, Note currentNote){
        if(currentNote==null){
            System.out.println("Select note");
        }else if (l.length<2){
            System.out.println("title needs text to enter");
        }else{String[] title = Arrays.copyOfRange(l, 1, l.length) ;
            currentNote.setTitle(title);
            currentNote.updateFile();
            System.out.println("Titled");}
    }

    public void link(String[] l, Note currentNote){
        if(currentNote==null){
            System.out.println("Select note");
        }else if (l.length<2){
            System.out.println("link needs a note to link to");
        }else{
            Note n = new Note(l[1]+".md");
            if (n.exists()){
                currentNote.linkNote(l[1]);
                currentNote.updateFile();
                System.out.println("Linked");
            }else{
                System.out.println("note tried to link does not exist");
            }
        }
    }

    public void scan(){
        try(Scanner s = new Scanner(System.in)){
            Note currentNote = null;
            boolean stop = false;
            while (!stop){
                String[] currentLine = s.nextLine().split("\\s+");
                switch(currentLine[0].toLowerCase()){
                    case "create":
                        currentNote = create(currentLine);
                        break;
                    case "title":
                        title(currentLine,currentNote);
                        break;
                    case "content":
                        content(currentLine, currentNote);
                        break;
                    case "open":
                        currentNote = open(currentLine);
                        break;
                    case "link":
                        link(currentLine, currentNote);
                        break;
                    case "stop": stop = true;
                        break;
                }
            }
        }

        System.out.println("Thank you for using Command Notes");
    }

    void main(String[] args){
        scan();
    }
}
