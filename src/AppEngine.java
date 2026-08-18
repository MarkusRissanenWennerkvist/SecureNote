import java.util.ArrayList;
import java.util.Scanner;

public class AppEngine {
    UserService userService = new UserService();
    NoteService noteService = new NoteService();


   //loop där jag kör menyn i konsollen fär att sedan kunna
  public void start(){
      Scanner input = new Scanner(System.in);
      int choise;



    while(true){
          System.out.println("Welcome please login or register \n" +
                  "===============================================\n" +
                  "1 login\n" +
                  "2 register\n" +
                  "3 exit");
        choise  = input.nextInt();
        input.nextLine();

          if(choise == 1){

            login();


          }else if(choise == 2){

              register();

        }else if(choise == 3){
              break;
        } else break;

      }
  }

  public void login(){
      Scanner input = new Scanner(System.in);
      int choise;
      //Login
      System.out.println("Please enter your name: ");
      String username = input.nextLine();
      System.out.println("Please enter your password: ");
      String password = input.nextLine();

      User loggedInUser = userService.login(username, password);

      if(loggedInUser != null){
          showUserMenu(loggedInUser);
      }

  }
  public void register(){
      Scanner input = new Scanner(System.in);
      int choise;
      //Register
      System.out.println("Please enter your name: ");
      String username = input.nextLine();
      System.out.println("Please enter your password: ");
      String password = input.nextLine();
      User user = new User(username, password);

      userService.register(user);
  }

  public void showUserMenu(User user){
      Scanner input = new Scanner(System.in);
      int choise;
      boolean loggedIn = true;

      while(loggedIn) {
          System.out.println("\nWelcome, " + user.getUsername() + "!\n" +
                  "================================================\n" +
                  "1 Create note\n" +
                  "2 View my notes\n" +
                  "3 Log out");

          choise = input.nextInt();
          input.nextLine();

          if (choise == 1) {
              System.out.println("Enter your note: ");
              String content = input.nextLine();
              noteService.CreateNote(user.getId(), content);
          } else if (choise == 2) {
              ArrayList<Note> notes = noteService.GetNotesForUser(user.getId());

              if (notes.isEmpty()) {
                  System.out.println("You have no notes yet.");
              } else {
                  System.out.println("Your notes:");
                  for (Note note : notes) {
                      System.out.println("- " + note.getContent());
                  }
              }
          } else if (choise == 3) {
              loggedIn = false;
              System.out.printf("Log out...");
          } else {
              System.out.println("Invalid choice, try again.");
          }
      }

  }

}
