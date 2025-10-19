import java.io.Serializable;

public class Task implements Serializable 
{
    private String name;
    private String priority;

    public Task(String name, String priority) 
    {
        this.name = name;
        this.priority = priority;
    }

    public String getName() 
    {
        return name; 
    
    }

    public void setName(String name) 
    { 
        this.name = name; 
    }

    public String getPriority() 
    { 
        return priority; 
    }
    
    public void setPriority(String priority) 
    { 
        this.priority = priority; 
    }

    @Override
    public String toString() 
    {
        return name + " - " + priority;
    }
}
