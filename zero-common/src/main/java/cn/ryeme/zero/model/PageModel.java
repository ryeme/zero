package cn.ryeme.zero.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/**
 * 分页模型，展示分页的数据.
 *
 * @author Liu Jian
 * @version v1 2024/9/17 16:41
 */
@Data
public class PageModel<T> implements Serializable {

    @Serial
    private static final long serialVersionUID = 6002254820865866726L;

    /**
     * 分页数
     */
    private int pageNum;

    /**
     * 分页页面大小.
     */
    private int pageSize;

    /**
     * 总记录数.
     */
    private long total;

    /**
     * 总页数.
     */
    private int pages;

    /**
     * 当前分页的数据.
     */
    private List<T> list = Collections.emptyList();

    public PageModel() {
    }

    public PageModel(int pageNum, int pageSize) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
    }

    public PageModel(int pageNum, int pageSize, long total, int pages, List<T> list) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.total = total;
        this.pages = pages;
        this.list = list;
    }

    /**
     * 创建一个空的分页对象.
     *
     * @param pageNum  分页页码
     * @param pageSize 分页每页的数据大小.
     * @return 空的分页对象.
     */
    public static <T> PageModel<T> ofEmpty(int pageNum, int pageSize) {
        return new PageModel<>(pageNum, pageSize);
    }

}
