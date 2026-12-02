class Counter
{
    private String name;
    
    Counter(String n)
    {
        name = n;
    }

    void DineInCounter(string item)
    {
        item=item+amount;
    }

    void OnlineCounter(string item)
    {
        if(item>=amount)
        {
            item=total-amount;
        }
        else
        {
            System.out.println("ItemUnavailable....");
        }
    }

    void display()
    {
        System.out.println(name);
        System.out.println(total);
    }
}