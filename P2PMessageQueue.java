/**
 * This Queue maintains the queue of messages coming from connected clients.
 */
public class P2PMessageQueue {

    private P2PMessage head = null;
    private P2PMessage tail = null;


    /**
     * This method allows adding a message object to the existing queue.
     * @param oMessage The P2PMessage object to be enqueued.
     */
    public synchronized void enqueue(P2PMessage oMessage){
       // adding
		if (head == null) {
			head = tail = oMessage;
		} else {
			tail.next = oMessage;
			tail = oMessage;
		}
//		#####################
//		### ADD CODE HERE ###
//		#####################
    }


    /**
     * This method allows removing a message object from the existing queue.
     * @return The P2PMessage object removed from the queue, or null if the queue is empty.
     */
    public synchronized P2PMessage dequeue(){
    // adding
		if (head == null) return null;

		P2PMessage temp = head;
		head = head.next;

		if (head == null) tail = null;

		return temp;
//		#####################
//		### ADD CODE HERE ###
//		#####################
    }


    public boolean hasNodes(){
		//adding
		return head != null;
//		#####################
//		### ADD CODE HERE ###
//		#####################
    }


	public P2PMessage getHead(){
		return head;
    }


	public P2PMessage getTail(){
		return tail;
    }
}

