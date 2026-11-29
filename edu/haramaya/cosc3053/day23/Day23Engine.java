
package edu.haramaya.cosc3053.day23;

public class Day23Engine {

    public static void main(String[] args) {

        // TODO 23.1: Initialize core components
        MyResource resource = new MyResource();

        // TODO 23.2: Execute task logic and validate invariants
        try (resource) {
            resource.use();
        }

        if (!resource.isClosed()) {
            throw new IllegalStateException("Resource was not closed.");
        }

        // TODO 23.3: Output confirmation results
        System.out.println("=== DAY 23: TRY-WITH-RESOURCES & AUTOCLOSEABLE RESOURCE SAFETY ===");
        System.out.println("Execution Completed Successfully.");
    }
}

class MyResource implements AutoCloseable {

    private boolean closed = false;

    public void use() {
        if (closed) {
            throw new IllegalStateException("Resource is already closed.");
        }
    }

    @Override
    public void close() {
        closed = true;
    }

    public boolean isClosed() {
        return closed;
    }
}
