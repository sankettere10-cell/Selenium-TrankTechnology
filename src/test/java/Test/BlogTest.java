
package Test;

import org.testng.annotations.Test;

import Base.BaseTest;
import Pages.Blog;

public class BlogTest extends BaseTest {

  
    @Test
    public void categories() throws InterruptedException {
        Blog blogPage = new Blog(driver);
        blogPage.categories();
    }
}