package Notes;

import java.io.IOException;
import java.util.Arrays;
import java.util.Scanner;

public class TextInterpreter {

    //creates a note file
    public Note create(String[] l){
        //if less than 2 words entered can't create a file
        if (l.length<2){
            System.out.println("create requires a note name");
            return null;
        }

        String name = l[1]+".md";
        Note n = new Note(name);
        //try needed in case creating a file throws an error
        try{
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

    //if note already exists then open here
    public Note open(String[] l){
        if(l.length<2){
            System.out.println("Select note to open");
            return null;
        }
        System.out.println("note opened");
        //need to add more error handling here - e.g. if file doesn't exist
        return new Note(l[1]+".md");
    }

    //I decided to make this add more content rather than replace content
    public void content(String[] l, Note currentNote){
        //can't add content if don't have a note open
        if(currentNote==null){
            System.out.println("Select note");
            //no content to add
        }else if (l.length<2){
            System.out.println("content needs text to enter");
        }else{
            //create array but ignore the word content
            String[] content = Arrays.copyOfRange(l, 1, l.length);
            currentNote.addContent(content);
            System.out.println("Content updated");
        }
    }

    // add/change markdown title (I have decided the rule that there can only be 1 title)
    public void title(String[] l, Note currentNote){
        if(currentNote==null){
            System.out.println("Select note");
        }else if (l.length<2){
            System.out.println("title needs text to enter");
        }else{String[] title = Arrays.copyOfRange(l, 1, l.length) ;
            currentNote.setTitle(title);
            System.out.println("Titled");}
    }

    //This adds a link to another file in the same folder
    public void link(String[] l, Note currentNote){
        if(currentNote==null){
            System.out.println("Select note");
        }else if (l.length<2){
            System.out.println("link needs a note to link to");
        }else{
            Note n = new Note(l[1]+".md");
            //Check if the note exists before adding the link
            if (n.exists()){
                currentNote.linkNote(l[1]);
                System.out.println("Linked");
            }else{
                System.out.println("note tried to link to does not exist");
            }
        }
    }

    //Contains most of the program
    public void scan(){
        //take input
        try(Scanner s = new Scanner(System.in)){
            Note currentNote = null;
            //check if user wants to stop editing notes
            boolean stop = false;
            while (!stop){
                String[] currentLine = s.nextLine().split("\\s+");
                //check command word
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
