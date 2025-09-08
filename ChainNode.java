
class ChainNode{
	ChainNode next;
	Object data;

ChainNode(ChainNode next,Object data)
	{
		this.next=next;
		this.data=data;
	}
ChainNode(Object data)
	{
		this.data=data;
		this.next=null;
	}
}