package minisocialnetworksystem;

import java.util.Scanner;

public class MiniSocialNetworkSystem {

  
    public static void main(String[] args) {
     SocialNetwork listOfUser=new SocialNetwork();   
     User user1=new User(7647,"nagham","nagham@gmail.com");
     User user2=new User(9537,"aya","aya@gmail.com");
     User user3=new User(7656,"ream","ream@gmail.com");
     User user4=new User(9747,"sara","sara@gmail.com");
     User user5=new User(4567,"jana","jana@gmail.com");
     User user6=new User(9854,"ahmed","ahmed@gmail.com");
     User user7=new User(9773,"ziad","ziad@gmail.com");
     User user8=new User(6723,"mohammed","mohammed@gmail.com");
     User user9=new User(9843,"mazen","mazen@gmail.com");
     User user10=new User(8712,"adel","adel@gmail.com");
     listOfUser.addUser(user1);
     listOfUser.addUser(user2);
     listOfUser.addUser(user3);
     listOfUser.addUser(user4);
     listOfUser.addUser(user5);
     listOfUser.addUser(user6);
     listOfUser.addUser(user7);
     listOfUser.addUser(user8);
     listOfUser.addUser(user9);
     listOfUser.addUser(user10);
     
     Graph friendship=new Graph(listOfUser);
     
     Scanner in =new Scanner(System.in);
        System.out.println("enter youer id");
     int id=in.nextInt();
     if(!listOfUser.checkUser(id)){
         System.out.println("you not exist in the system");
         return;
     }
     int value;
     do{
     System.out.println("healo dear");
     System.out.println("what do you want");
     System.out.println("1: you want add Friend");
     System.out.println("2: you want remove Friend");
     System.out.println("3: you want show Friends");
     System.out.println("4: you want check Friendship");
     System.out.println("5: you want BFS");
     System.out.println("6: you want show mutual Friends between you and outher someone");
     System.out.println("7: you want show friend Suggestions");
     System.out.println("8: you want exist");
     System.out.println("enter num of operation");
     value=in.nextInt();
     switch(value){
         case 1:
             System.out.println("enter id of person");
             int personId=in.nextInt();
             friendship.addFriendship(id,personId);
             break;
             
         case 2:
             System.out.println("enter id of friend");
             int personId2=in.nextInt();
             friendship.removeFriendship(id,personId2);
             break;
             
         case 3:
             friendship.showFriendsAUser(id);
             break; 
             
         case 4:
             System.out.println("enter id of person");
             int personId3=in.nextInt();
             System.out.println(friendship.checkFriendship(id,personId3));
             break;
             
         case 5:
             System.out.println("enter id of person");
             int personId4=in.nextInt();
             friendship.BFS(id,personId4);
             break;
             
         case 6:
             System.out.println("enter id of person");
             int personId5=in.nextInt();
             friendship.mutualFriends(id,personId5);
             break;
             
         case 7:
             friendship.friendSuggestions(id);
             break; 
            
         case 8:
             System.out.println("goodbye");
             break;
             
         default:
             System.out.println("try again");
     }
     }while(value!=8);
     
    }
    
    
}
