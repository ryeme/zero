package com.ryeme.zero.model;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.ArrayList;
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
    private long totalRow;

    /**
     * 总页数.
     */
    private int totalPage;

    /**
     * 当前分页的数据.
     */
    private List<T> data = Collections.emptyList();

    public PageModel(){
    }

    public PageModel(int pageNum, int pageSize) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
    }

    public PageModel(int pageNum, int pageSize, long totalRow, int totalPage, List<T> data) {
        this.pageNum = pageNum;
        this.pageSize = pageSize;
        this.totalRow = totalRow;
        this.totalPage = totalPage;
        this.data = data;
    }

    /**
     * 创建一个空的分页对象.
     *
     * @param pageNum  分页页码
     * @param pageSize 分页每页的数据大小.
     * @return 空的分页对象.
     */
    public static <T> PageModel<T> ofEmpty(int pageNum, int pageSize) {
        PageModel<T> page = new PageModel<>(pageNum, pageSize);
        page.setTotalRow(0L);
        page.setTotalPage(0);
        page.setData(new ArrayList<>(0));

        return page;
    }

}
