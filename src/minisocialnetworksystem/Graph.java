package minisocialnetworksystem;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

public class Graph {
  private HashMap<Integer,ArrayList<Integer>> graph;
  SocialNetwork obj=null;
   Graph(SocialNetwork obj){
    this.obj=obj;
    graph=new HashMap<>();
   }
   public void addFriendship(int id1,int id2){
   if(obj.checkUser(id1) && obj.checkUser(id2)){
       graph.putIfAbsent(id1,new ArrayList<>());
       graph.putIfAbsent(id2,new ArrayList<>());
       if(graph.get(id1).contains(id2) && graph.get(id2).contains(id1)){
           System.out.println("they are already friends"); 
           return;
        }
       graph.get(id1).add(id2);
       graph.get(id2).add(id1);
   }
   else{
       System.out.println("The user does not exist in the system");
   }
}
   public void showFriendsAUser(int userId){
       if(!obj.checkUser(userId)){
         System.out.println("The user does not exist in the system");
         return;
       }
       if(!graph.containsKey(userId)){
           System.out.println("this user has no friends");
           return;
       }
      for(Integer friend:graph.get(userId)){
          System.out.println(obj.getUser(friend).getName());
      } 
   }
    public void removeFriendship(int id1,int id2){
        if(!obj.checkUser(id1) || !obj.checkUser(id2)){
         System.out.println("The user does not exist in the system");
         return;
       }
   if(graph.containsKey(id1) && graph.containsKey(id2)){
       if(graph.get(id1).contains(id2) && graph.get(id2).contains(id1)){
       graph.get(id1).remove(id2);
       graph.get(id2).remove(id1);
       }
       else{
           System.out.println("they are not friends");
       }
   }
   else{
       System.out.println("this user has no friends");
   }
}
    public boolean checkFriendship(int id1,int id2){
        if(!obj.checkUser(id1) || !obj.checkUser(id2)){
         System.out.println("The user does not exist in the system");
         return false;
       }
     if(graph.containsKey(id1) && graph.containsKey(id2)){
       if(graph.get(id1).contains(id2) && graph.get(id2).contains(id1)){
         return true;  
       } 
       else{
           System.out.println("they are not friends");
           return false;
       }
    }
     else{
      return false;
     }
}
    public void BFS(int id1,int id2){
        if(!obj.checkUser(id1) || !obj.checkUser(id2)){
         System.out.println("The user does not exist in the system");
         return;
       } 
        if(!graph.containsKey(id1) || !graph.containsKey(id2)){
           System.out.println("this user has no friends");
           return;
        }
        HashMap<Integer,Boolean> visited=new HashMap<>();
        HashMap<Integer,Integer> parent=new HashMap<>();
        Queue<Integer> queue=new LinkedList();
        queue.add(id1);
        visited.put(id1,true);
        parent.put(id1,-1);
        while(!queue.isEmpty()){
          int current=queue.poll();
            if(current==id2){
               ArrayList<Integer> path=new ArrayList<>();
               int temp=id2;
               while(temp!=-1){
                 path.add(temp);
                 temp=parent.get(temp);
               }
                for (int i =path.size()-1 ;i >= 0; i--) {
                   int id=path.get(i);
                    System.out.print(obj.getUser(id).getName());
                    if(i!=0){
                        System.out.print("->");
                    }
                }
                System.out.println("");
                return;
            }
            for(int neighbor:graph.get(current)){
              if(!visited.containsKey(neighbor)){
                 queue.add(neighbor);
                 visited.put(neighbor,true);
                 parent.put(neighbor,current);
              }  
            }
        }
        System.out.println("no path exisit between the user");
    }
    public void mutualFriends(int id1,int id2){
     if(!obj.checkUser(id1) || !obj.checkUser(id2)){
         System.out.println("The user does not exist in the system");
         return;
       } 
        if(!graph.containsKey(id1) || !graph.containsKey(id2)){
           System.out.println("this user has no friends");
           return;
        }
        //hashset insted of nested loop because performance
        HashSet<Integer> friend1=new HashSet<>(graph.get(id1));
        boolean flag=false;
         for(int friend2:graph.get(id2)){
              if(friend1.contains(friend2)){
                  System.out.println(obj.getUser(friend2).getName());
                  flag=true;
              }   
            }
        if(!flag){
            System.out.println("no mutual friends found");  
        }
    }
    public void friendSuggestions(int id){
      if(!obj.checkUser(id)){
         System.out.println("The user does not exist in the system");
         return;
       } 
      if(!graph.containsKey(id)){
           System.out.println("this user has no friends");
           return;
        }
      HashSet<Integer> friend1=new HashSet<>(graph.get(id));
      HashSet<Integer> Suggestions=new HashSet<>();
      for(int friend:friend1){
       for(int fri:graph.get(friend)){
        if(fri!=id && !friend1.contains(fri)){
           Suggestions.add(fri);
        }   
       }  
      }
      for(int friend:Suggestions){
         System.out.println(obj.getUser(friend).getName()); 
      }
      if(Suggestions.isEmpty()){
            System.out.println("no Suggestions friends found");  
        }
    }
}