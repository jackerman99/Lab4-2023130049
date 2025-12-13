package com.hit;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class Solution8Test {

    @Test
    public void testNumIslands() {
        // 创建 Solution8 类的实例
        Solution8 solution = new Solution8();

        /* 测试用例 1 */
        char[][] grid1 = {
            {'1','1','1','1','0'},
            {'1','1','0','1','0'},
            {'1','1','0','0','0'},
            {'0','0','0','0','0'}
        };
        // 你的预期是 1，这里用 assertEquals 断言它必须是 1
        assertEquals(1, solution.numIslands(grid1));

        /* 测试用例 2 */
        char[][] grid2 = {
            {'1','1','0','0','0'},
            {'1','1','0','0','0'},
            {'0','0','1','0','0'},
            {'0','0','0','1','1'}
        };
        // 你的预期是 3，这里用 assertEquals 断言它必须是 3
        assertEquals(3, solution.numIslands(grid2));
    }
}