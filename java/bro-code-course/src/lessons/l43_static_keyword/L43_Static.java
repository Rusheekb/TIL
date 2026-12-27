package lessons.l43_static_keyword;

public class L43_Static{
    public static void main(String[] args) {
        
        Friend friend1 = new Friend("Spongebob");
        Friend friend2 = new Friend("Patrick");
        Friend friend3 = new Friend("Squidward");
        Friend friend4 = new Friend("Sandy");
        Friend friend5 = new Friend("Garry");

        Friend.showFriends();
    }
}
