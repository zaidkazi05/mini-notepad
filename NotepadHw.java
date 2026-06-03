import java.awt.*;
import java.awt.event.*;
import java.io.*;


class MyMenuBar extends MenuBar implements ActionListener{
    Menu fileMenu,editMenu;
    MenuItem open, save,find,replace;
    Frame parent;
    TextArea ta;
    MyMenuBar(Frame parent,TextArea ta){
        this.parent = parent;
        this.ta = ta;
        MenuShortcut findShortcut = new MenuShortcut(KeyEvent.getExtendedKeyCodeForChar('F'),false);
        MenuShortcut replaceShortcut = new MenuShortcut(KeyEvent.getExtendedKeyCodeForChar('H'),false);
        MenuShortcut openShortcut = new MenuShortcut(KeyEvent.getExtendedKeyCodeForChar('O'),false);
        MenuShortcut saveShortcut = new MenuShortcut(KeyEvent.getExtendedKeyCodeForChar('S'),false);
        fileMenu = new Menu("File");
        editMenu = new Menu("Edit");
        add(fileMenu);
        add(editMenu);
        open = new MenuItem("Open",openShortcut);
        save = new MenuItem("Save",saveShortcut);
        fileMenu.add(open);
        fileMenu.add("-");
        fileMenu.add(save);
        find = new MenuItem("Find",findShortcut);
        replace = new MenuItem("Replace",replaceShortcut);
        editMenu.add(find);
        editMenu.addSeparator();
        editMenu.add(replace);

        find.addActionListener(this);
        replace.addActionListener(this);
        open.addActionListener(this);
        save.addActionListener(this);
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == find){
            FindDialogBox fdb = new FindDialogBox(parent,ta);
            
            
        }
        else if(ae.getSource()==replace){
            // System.out.println("replace was pressed!!");
            ReplaceDialogBox rdb = new ReplaceDialogBox(parent, ta);
        }
        else if(ae.getSource()==open){
            OpenDialogBox odb  = new OpenDialogBox(parent ,ta);
        }

        else if(ae.getSource()==save){
            System.out.println("save was pressed");
            SaveDialogBox sdb = new SaveDialogBox(parent,ta);
        }
    }
}
class CloseDialog extends Dialog implements ActionListener{
    Button yes,no,cancel;
    TextArea ta;
    Frame parent;
    Panel buttons;
    CloseDialog(Frame parent,TextArea ta){
        super(parent,"Exit");
        setLayout(new GridLayout(2,1));
        setVisible(true);
        setSize(200, 200);
        this.parent = parent;
        buttons = new Panel();
        buttons.setLayout(new FlowLayout());
        this.ta = ta;
        yes = new Button("Yes");
        no = new Button("No");
        cancel = new Button("Cancel");
        add(new Label("Do u want to save before exiting?"));
        buttons.add(yes);
        buttons.add(no);
        buttons.add(cancel);
        buttons.validate();
        add(buttons);
        yes.addActionListener(this);
        no.addActionListener(this);
        cancel.addActionListener(this);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we){
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource() == yes){
            setVisible(false);
            new SaveDialogBox(parent, ta);
            System.exit(0);
        }
        else if(ae.getSource() == no){
            System.exit(0);
        }
        else if(ae.getSource() == cancel){
            dispose();
        }
    }
}
class OpenDialogBox extends FileDialog{
    String openString = "";
    String newString = "";
    TextArea ta;
    OpenDialogBox(Frame parent,TextArea ta){
        super(parent,"Open",FileDialog.LOAD);
        this.ta = ta;
        setVisible(true);
        setSize(250,250);
        newString = "";
        if(getDirectory()!=null && getFile()!=null){

            if(getFile().endsWith(".zk")){
                
                openString = getDirectory()+getFile();
                int msg ;
                String message;
                try{
                    File f = new File(openString);
                    BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f),"ISO-8859-1"));

                    while((msg = br.read())!=-1){
                        newString+=(char)msg;
                    }
                    br.close();

                }
                catch(IOException ex){
                    System.out.println("IOException occurred");
                }
                // System.out.println(newString);
                // System.out.println(newString);
                
                // message = ta.getText();
                ta.setText(cipherToPlain(newString));

            }
            else{

                openString = getDirectory()+getFile();
                int msg ;
                try{
                    File f = new File(openString);
                    BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(f)));

                    while((msg = br.read())!=-1){
                        newString+=(char)msg;
                    }
                    ta.setText(newString);
                    br.close();

                }
                catch(IOException ex){System.out.println("IOException occurred");}
                ta.setText(newString);
            
            }
        }
    }

    String cipherToPlain(String message){
        String returnString = "";
        char[] arr,newArr;
        int key = 5;
        arr = message.toCharArray();
        newArr = new char[arr.length];

        for (int i = 0; i < arr.length; i++) {
            // if(arr[i] == '?'){
            //     System.out.println("Hello   ");
            //     newArr[i] = '{';
            //     System.out.println("newArr["+i+"] = "+newArr[i]+"\t\t\t\t\tarr["+i+"] = "+arr[i]);

            // }
            // else{
                // System.out.println((int)arr[i]);
                newArr[i] = (char)((int)arr[i] - key);
                // System.out.println("newArr["+i+"] = "+newArr[i]+"\t\t\t\t\tarr["+i+"] = "+arr[i]);

            // }
            // System.out.println("newArr["+i+"] = "+newArr[i]+"\t\t\t\t\tarr["+i+"] = "+arr[i]);
        }
        returnString = new String(newArr);
        return returnString;
    }
}

class SaveDialogBox extends FileDialog{
    String saveString ;
    TextArea ta;
    String taText;
    SaveDialogBox(Frame parent,TextArea ta){

        super(parent,"Save as",FileDialog.SAVE);
        this.ta = ta;
        setVisible(true);
        saveString = "";
        setSize(250,250);
        taText = ta.getText();
        if(this.getDirectory() != null && this.getFile() != null){
            if(getFile().endsWith(".zk")){
                // System.out.println("isme kuch nahi likha hai!");
                saveString = getDirectory()+getFile();
                int msg ;
                String message;
                try{
                    File f = new File(saveString);
                    
                    FileOutputStream fos = new FileOutputStream(f, false);
                
                    taText = plainToCipher(ta.getText());

                    for (int i = 0; i < taText.length(); i++) {
                        fos.write((int)taText.charAt(i));
                    }

                    fos.close();
                    
                }
                catch(IOException ex){
                    System.out.println("IOException occurred");
                }
                // System.out.println(saveString);
                
                // message = ta.getText();
                // ta.setText(plainToCipher(saveString));

            }
            else{

                saveString = getDirectory() + getFile();
                String msg = ta.getText();
                try{
                    File f = new File(saveString);
                    FileOutputStream fos = new FileOutputStream(f, false);
                    for (int i = 0; i < taText.length(); i++) {
                        fos.write((int)taText.charAt(i));
                    }
                    fos.close();
                }
                catch(IOException ex){
                    System.out.println("IOException occurred");
                }
            
            }
        }

        
           
    }

    String plainToCipher(String message){
        String returnString = "";
        char[] arr,newArr;
        int key = 5;
        
        arr = message.toCharArray();
        //for (int i = 0; i < arr.length; i++) {
            // System.out.println("arr[0] = "+arr[i]);
        //}

        newArr = new char[arr.length];
        for (int i = 0; i < arr.length; i++) {
            // System.out.println((int)arr[i]);
           
            newArr[i] = (char)(arr[i] + key);
            // System.out.println("newArr[i]"+(int)newArr[i]);
        }

        

        returnString = new String(newArr);
        // System.out.println("Return string = "+(int)returnString.charAt(0));
        return returnString;
    }
}

class FindDialogBox extends Dialog implements ActionListener{
    TextField findWhat;
    Button find,findNext;
    Label isFound;
    Panel p1,p2;
    TextArea ta;
    int newLineFoundAt = 0;
    int startIndex,endIndex;
    FindDialogBox(Frame parent,TextArea ta){
        super(parent,"Find",false);
        endIndex = 0;
        setVisible(true);
        setSize(250,200);
        this.ta = ta;
        findWhat = new TextField(15);
        find = new Button("Find");
        findNext = new Button("Find Next");
        isFound = new Label("");
        setLayout(new GridLayout(3,1));
        p1 = new Panel();
        p1.add(new Label("Find What:",Label.LEFT));
        p1.add(findWhat);
        add(p1);
        p2 = new Panel();
        setLayout(new FlowLayout(FlowLayout.CENTER));
        p2.add(find);
        p2.add(findNext);
        add(p2);
        add(isFound);
        find.addActionListener(this);
        findNext.addActionListener(this);
        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we){
                dispose();
            }
        });



        
    }



    public void actionPerformed(ActionEvent ae){
        String findString ,taText;
        String newString;
        char[] newArr;
        findString = findWhat.getText();
        taText = ta.getText();
        if(ae.getSource() == find){
            newString = ta.getText();
            
            newArr = newString.toCharArray();
            int size = newArr.length;
            int j = 0;
            for (int i = 0; i < size; i++) {
                j = i;
                if(newArr[i] == '\r'){
                    while(j<size-1){
                        newArr[j] = newArr[j+1];
                        j++;
                    }
                    size = size-1;
                }
            }

            newString = new String(newArr,0,size);

            if(findString!=null){
                startIndex = newString.indexOf(findString);
            }
            if(startIndex==-1){
                isFound.setText("Not found");
            }
            else{
                
                endIndex = startIndex+findString.length();
                ta.select(startIndex, endIndex);
                ta.requestFocus();
            }
            validate();
        }
        else if(ae.getSource()==findNext){
            newString = ta.getText();
            
            newArr = newString.toCharArray();
            int size = newArr.length;
            int j = 0;
            for (int i = 0; i < size; i++) {
                j = i;
                if(newArr[i] == '\r'){
                    while(j<size-1){
                        newArr[j] = newArr[j+1];
                        j++;
                    }
                    size = size-1;
                }
            }

            newString = new String(newArr,0,size);
            // System.out.println("new string = "+newString);
            startIndex = newString.indexOf(findString,endIndex);
             if(startIndex==-1){
                ta.requestFocus();
            }
            else{
                
                endIndex = startIndex+findString.length();
                ta.select(startIndex, endIndex);
                
                
                ta.requestFocus();
             
            }
        }
    }

    
}

class ReplaceDialogBox extends Dialog implements ActionListener{
    TextArea ta;
    Panel p1,p2,p3;
    TextField findWhat;
    TextField replaceWith;
    Button replace;
    String replaceString,taText,newString;
    char[] newArr;
    int startIndex,endIndex;
    String findString;
    Button replaceAll;
    Label msg;
    ReplaceDialogBox(Frame parent,TextArea ta){
        super(parent,"Replace",false);
        this.ta = ta;
        setVisible(true);
        setSize(250,200);
        setLayout(new GridLayout(4,1));
        findWhat = new TextField(15);
        p1 = new Panel();
        p1.setLayout(new FlowLayout());
        p1.add(new Label("Find what: "));
        p1.add(findWhat);
        add(p1);
        replaceWith = new TextField(15);
        p2 = new Panel();
        p2.setLayout(new FlowLayout());
        p2.add(new Label("Replace with: "));
        p2.add(replaceWith);
        add(p2);
        p3 = new Panel();
        p3.setLayout(new FlowLayout());
        replace = new Button("Replace");
        replaceAll = new Button("Replace All");
        p3.add(replace);
        p3.add(replaceAll);
        
        add(p3);
        msg = new Label("");
        add(msg);
        replace.addActionListener(this);
        replaceAll.addActionListener(this);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent we){
                dispose();
            }
        });

        replaceString = "";
        findString = "";
        startIndex = 0;
        endIndex = 0;
    }

    public void actionPerformed(ActionEvent ae){
        if(ae.getSource()==replace){
            taText = ta.getText();
            replaceString = replaceWith.getText();
            findString = findWhat.getText();
        
            newString = ta.getText();
            
            newArr = newString.toCharArray();
            int size = newArr.length;
            int j = 0;
            for (int i = 0; i < size; i++) {
                j = i;
                if(newArr[i] == '\r'){
                    while(j<size-1){
                        newArr[j] = newArr[j+1];
                        j++;
                    }
                    size = size-1;
                }
            }

            newString = new String(newArr,0,size);

            if(findString!=null){
                startIndex = newString.indexOf(findString);
            }
            if(startIndex==-1){
                msg.setText("Not found");
            }
            else{
                
                endIndex = startIndex+findString.length();
                
                ta.replaceRange(replaceString, startIndex, endIndex);
                ta.requestFocus();
            }
            validate();
        }

        else if(ae.getSource()==replaceAll){
            taText = ta.getText();
            replaceString = replaceWith.getText();
            findString = findWhat.getText();
        
            // System.out.println("10th index : "+ta.getText().charAt(10));
            newString = ta.getText();
            
            newArr = newString.toCharArray();
            int size = newArr.length;
            int j = 0;
            for (int i = 0; i < size; i++) {
                j = i;
                if(newArr[i] == '\r'){
                    while(j<size-1){
                        newArr[j] = newArr[j+1];
                        j++;
                    }
                    size = size-1;
                }
            }
            newString = new String(newArr,0,size);
            startIndex = newString.indexOf(findString);
            endIndex = startIndex + findString.length();
            // int lastIndex = newString.lastIndexOf(findString)+findString.length();
            if(startIndex==-1){
                msg.setText("Not found");
            }
            else{
                
                while(startIndex!=-1){
                    // System.out.println("startIndex = "+startIndex);
                    // System.out.println("endIdx = "+endIndex);
                    
                
                    // ta.select(startIndex,endIndex);
                    
                    
                 
                    // System.out.println("yahaa");
                    ta.replaceRange(replaceString, startIndex, startIndex+findString.length());
                    
                    newString = ta.getText();
            
                    newArr = newString.toCharArray();
                    size = newArr.length;
                    j = 0;
                    for (int i = 0; i < size; i++) {
                        j = i;
                        if(newArr[i] == '\r'){
                            while(j<size-1){
                                newArr[j] = newArr[j+1];
                                j++;
                            }
                            size = size-1;
                        }
                    }
                    newString = new String(newArr,0,size);
                    
                    startIndex = newString.indexOf(findString);
                    // endIndex = startIndex + findString.length();
                    // System.out.println("startIndex = "+startIndex);
                    // System.out.println("endIdx = "+endIndex);
                }
                
            }           
        }

    }
}
                                                                                                        
public class NotepadHw extends Frame {
    TextArea ta ;
    Frame myObj;
    NotepadHw(){
        super("Notepad");
        ta = new TextArea("",100,80,TextArea.SCROLLBARS_VERTICAL_ONLY);
        setMenuBar(new MyMenuBar(this,ta));
        add(ta);
        myObj = this;
        setSize(500,500);
        setVisible(true);
        addWindowListener(new WindowAdapter(){
            public void windowClosing(WindowEvent we){
                new CloseDialog(myObj, ta);
            }
        });

        

    }



 
    public static void main(String[] args) {
        
        new NotepadHw();
    }
}
