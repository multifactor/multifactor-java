package com.multifactor;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.function.Function;

/**
 * One page of a list call: its items and the cursor of the next. Iterating it
 * gives every item of the list, page by page.
 */
public final class Page<T> implements Iterable<T> {
    private final List<T> data;
    private final String nextCursor;
    private final Function<String, Page<T>> fetch;

    Page(List<T> data, String nextCursor, Function<String, Page<T>> fetch) {
        this.data = List.copyOf(data);
        this.nextCursor = nextCursor;
        this.fetch = fetch;
    }

    public List<T> data() {
        return data;
    }

    public String nextCursor() {
        return nextCursor;
    }

    public boolean hasNextPage() {
        return nextCursor != null && !nextCursor.isEmpty();
    }

    /** The next page; throws when this is the last. */
    public Page<T> nextPage() {
        if (!hasNextPage()) {
            throw new NoSuchElementException("This is the last page.");
        }
        return fetch.apply(nextCursor);
    }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private Page<T> page = Page.this;
            private int index = 0;

            @Override
            public boolean hasNext() {
                while (index >= page.data.size()) {
                    if (!page.hasNextPage()) {
                        return false;
                    }
                    page = page.nextPage();
                    index = 0;
                }
                return true;
            }

            @Override
            public T next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return page.data.get(index++);
            }
        };
    }

    @Override
    public String toString() {
        return "Page(" + data.size() + " items, next " + nextCursor + ")";
    }
}
