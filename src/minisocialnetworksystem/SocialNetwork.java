package minisocialnetworksystem;

import java.util.HashMap;

public class SocialNetwork {
private HashMap<Integer,User> users =new HashMap<>(); 
private int count=0; 


public void addUser(User user){
  if(!users.containsKey(user.getId())){
    users.put(user.getId(), user);
    count++;
    }
  else{
      System.out.println("this user already exists");
  }
}
public void showUsers(){
    for(User user:users.values()){
        System.out.println(user.dataOfUser());  
    }
}
public User getUser(int userId){
  return users.get(userId);
}

    public int getCount() {
        return count;
    }
public boolean checkUser(int id){
   return users.containsKey(id);
 }

}