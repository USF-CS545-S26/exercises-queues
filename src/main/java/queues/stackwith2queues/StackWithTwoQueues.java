package queues.stackwith2queues;

import solution.circulararray.ArrayQueue;
import solution.circulararray.Queue;
import stacks.Stack;

import java.util.NoSuchElementException;

// Implement a stack (push, pop, empty) with 2 queues and no additional memory
public class StackWithTwoQueues implements Stack {
    private Queue queue1 = new ArrayQueue(100);
    private Queue queue2 = new ArrayQueue(100);

    @Override
    public void push(int elem) {
       // FILL IN CODE:

    }

    @Override
    public int pop() {
        if (queue1.empty())
            throw new NoSuchElementException("Empty stack");
        // FILL IN CODE:

        return 0; // change
    }

    @Override
    public boolean empty() {
        // FILL IN CODE
        return false; // change
    }

    @Override
    public int peek() {
        // Do not worry about this one
        throw new UnsupportedOperationException();
    }
}
