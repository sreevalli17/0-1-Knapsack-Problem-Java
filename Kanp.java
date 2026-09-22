import java.util.Scanner;
class knaptest
{
    int n,m;
    int v[][]=new int[20][20];
    int w[]=new int[20];
    int p[]=new int[20];
    void input()
    {
        Scanner s=new Scanner(System.in);
        System.out.println("enter the value of n");
        n=s.nextInt();
        for(int i=1;i<=n;i++)
        {
            System.out.println("Enter the Weight and profit of "+i+"..object");
            w[i]=s.nextInt();
            p[i]=s.nextInt();
        }
        System.out.println("Enter the capacity of knapscak");
        m=s.nextInt();
        
    }
    int max(int a,int b)
    {
        return a>b?a:b;
    }
    void opt_soln()
    {
        for(int i=0;i<=n;i++)
        {
            for(int j=0;i<=m;j++)
            {
                if(i==0||j==0)
                    v[i][j]=0;
                else if(j<w[i])
                    v[i][j]=v[i-1][j];
                else 
                    v[i][j]=max(v[i-1][j],v[i-1][j-w[i]]+p[i]);
            }
        }
    }
    void output()
    {
        int i,j,x[];
        x=new int[20];
        System.out.println("optimal soln");
        for(i=0;i<=n;i++)
        {
            for(j=0;j<=m;j++)
            {
                System.out.println(v[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println("optimsl sonis"+v[n][m]);
        System.out.println();
        for(i=0;i<=n;i++)
            x[i]=0;
            i=n;
            j=m;
        while(i!=0 &&j!=0)
        {
            if(v[i][j]!=v[i-1][j])
            {
                x[i]=1;
                j=j-w[i];
            }
            i=i-1;
        }
        System.out.println("object selcted ");
        for(i=1;i<=n;i++)
            if(x[i]==1)
                System.out.println(i);
    }
}
public class Kanp
{
    public static void main(String args[])
    {
        knaptest k=new knaptest();
        k.input();
        k.opt_soln();
        k.output();
    }
}