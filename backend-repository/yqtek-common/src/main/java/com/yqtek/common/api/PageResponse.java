package com.yqtek.common.api;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class PageResponse<T> {

    private List<T> records;
    private long total;
    private long page;
    private long size;
    private long pages;
    private boolean hasPrevious;
    private boolean hasNext;

    public PageResponse() {
    }

    public PageResponse(List<T> records, long total, long page, long size) {
        this.records = records == null ? Collections.emptyList() : records;
        this.total = Math.max(total, 0L);
        this.page = Math.max(page, 1L);
        this.size = Math.max(size, 0L);
        refreshNavigation();
    }

    public static <T> PageResponse<T> of(List<T> records, long total, long page, long size) {
        return new PageResponse<>(records, total, page, size);
    }

    public static <T> PageResponse<T> empty(long page, long size) {
        return new PageResponse<>(Collections.emptyList(), 0L, page, size);
    }

    private static long calculatePages(long total, long size) {
        if (total <= 0L || size <= 0L) {
            return 0L;
        }
        return (total + size - 1L) / size;
    }

    private void refreshNavigation() {
        this.pages = calculatePages(this.total, this.size);
        this.hasPrevious = this.page > 1L && this.pages > 0L;
        this.hasNext = this.pages > 0L && this.page < this.pages;
    }

    public List<T> getRecords() {
        return records;
    }

    public void setRecords(List<T> records) {
        this.records = records == null ? Collections.emptyList() : records;
    }

    public long getTotal() {
        return total;
    }

    public void setTotal(long total) {
        this.total = Math.max(total, 0L);
        refreshNavigation();
    }

    public long getPage() {
        return page;
    }

    public void setPage(long page) {
        this.page = Math.max(page, 1L);
        refreshNavigation();
    }

    public long getSize() {
        return size;
    }

    public void setSize(long size) {
        this.size = Math.max(size, 0L);
        refreshNavigation();
    }

    public long getPages() {
        return pages;
    }

    public void setPages(long pages) {
        this.pages = Math.max(pages, 0L);
        this.hasPrevious = this.page > 1L && this.pages > 0L;
        this.hasNext = this.pages > 0L && this.page < this.pages;
    }

    public boolean isHasPrevious() {
        return hasPrevious;
    }

    public void setHasPrevious(boolean hasPrevious) {
        this.hasPrevious = hasPrevious;
    }

    public boolean isHasNext() {
        return hasNext;
    }

    public void setHasNext(boolean hasNext) {
        this.hasNext = hasNext;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof PageResponse<?> that)) {
            return false;
        }
        return total == that.total
                && page == that.page
                && size == that.size
                && pages == that.pages
                && hasPrevious == that.hasPrevious
                && hasNext == that.hasNext
                && Objects.equals(records, that.records);
    }

    @Override
    public int hashCode() {
        return Objects.hash(records, total, page, size, pages, hasPrevious, hasNext);
    }

    @Override
    public String toString() {
        return "PageResponse[records=" + records
                + ", total=" + total
                + ", page=" + page
                + ", size=" + size
                + ", pages=" + pages
                + ", hasPrevious=" + hasPrevious
                + ", hasNext=" + hasNext + "]";
    }
}
