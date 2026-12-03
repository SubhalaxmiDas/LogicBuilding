class CountOccurence 
{
    public static void main(String[] args) 
    {
        String str = "hello";
        for(int i = 0; i < str.length(); i++) 
        {
            if(str.indexOf(str.charAt(i)) != i) 
            {
                continue;
            }
            int count = 0;
            for(int j = 0; j < str.length(); j++) 
            {

                if(str.charAt(i) == str.charAt(j)) 
                {
                    count++;
                }
            }
            System.out.println(str.charAt(i) + " = " + count);
        }
    }
}

OP: 
h=1
e=1
l=2
o=1
