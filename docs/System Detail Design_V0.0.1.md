
# 数据库表设计
字典表：dict(id, domain, code, name, is_delete, create_time, create_user, update_time, update_user)
```sql
CREATE TABLE `dict` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT 'id',
  `domain` varchar(32) DEFAULT '' COMMENT '使用的域系统，枚举值：merchant_sys',
  `code` varchar(32) DEFAULT '' COMMENT '字典名称',
  `name` varchar(32) DEFAULT '' COMMENT '字典code',
  `is_delete` tinyint(4) DEFAULT 0 COMMENT '是否删除 枚举值： 0 未删除  1已删除',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` varchar(64) DEFAULT '' COMMENT '创建者',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` varchar(32) DEFAULT '' COMMENT '修改者',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='字典表';
```

图书表：book(id, title, author, isbn, publisher, publish_date, price, min_price, max_price, description, tag, bookType, is_delete, create_user, update_time, update_user)
```sql
CREATE TABLE `book` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT 'id',
  `title` varchar(256) DEFAULT '' COMMENT '图书书名',
  `author` varchar(64) DEFAULT '' COMMENT '作者',
  `isbn` varchar(64) DEFAULT '' COMMENT 'isbn',
  `publisher` varchar(256) DEFAULT '' COMMENT '出版发行商',
  `publish_date` DATETIME DEFAULT '' COMMENT '出版时间',
  `price` int DEFAULT 0 COMMENT '定价，单位：分',
  `min_price` int DEFAULT 0 COMMENT '最低价，单位：分',
  `max_price` int DEFAULT 0 COMMENT '最高价，单位：分',
  `description` varchar(2048) DEFAULT '' COMMENT '描述',
  `tag` varchar(512) DEFAULT '' COMMENT '标签',
  `book_type` varchar(16) DEFAULT '' COMMENT '图书类型 枚举：EBOOK, PRINTED, AUDIO',
  `is_delete` tinyint(4) DEFAULT 0 COMMENT '是否删除 枚举值： 0 未删除  1已删除',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` varchar(64) DEFAULT '' COMMENT '创建者',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` varchar(32) DEFAULT '' COMMENT '修改者',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书表';
```

电子书：e_book(id, book_id, file_size, format, is_delete, create_user, update_time, update_user)
```sql
CREATE TABLE `e_book` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT 'id',
  `book_id` bigint(20) NOT NULL COMMENT '图书表主键id',
  `file_size` decimal(6, 2) DEFAULT 0 COMMENT '文件大小 MB',
  `format` varchar(16) DEFAULT '' COMMENT '电子书格式，枚举 EPUB, PDF',
  `is_delete` tinyint(4) DEFAULT 0 COMMENT '是否删除 枚举值： 0 未删除  1已删除',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` varchar(64) DEFAULT '' COMMENT '创建者',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` varchar(32) DEFAULT '' COMMENT '修改者',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='电子书表';
```

纸质书：printed_book(id, book_id, pageCount, weight, is_delete, create_user, update_time, update_user)
```sql
CREATE TABLE `printed_book` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT 'id',
  `book_id` bigint(20) NOT NULL COMMENT '图书表主键id',
  `pageCount` int DEFAULT 0 COMMENT '总页数',
  `weight` int DEFAULT 0 COMMENT '重量，单位: 克',
  `is_delete` tinyint(4) DEFAULT 0 COMMENT '是否删除 枚举值： 0 未删除  1已删除',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` varchar(64) DEFAULT '' COMMENT '创建者',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` varchar(32) DEFAULT '' COMMENT '修改者',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='纸质表';
```

有声书：audio_book(id, book_id, duration, narrator, is_delete, create_user, update_time, update_user)
```sql
CREATE TABLE `audio_book` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT 'id',
  `book_id` bigint(20) NOT NULL COMMENT '图书表主键id',
  `duration` int DEFAULT 0 COMMENT '播放时长，单位：分钟',
  `narrator` varchar(64) DEFAULT '' COMMENT '旁白者',
  `is_delete` tinyint(4) DEFAULT 0 COMMENT '是否删除 枚举值： 0 未删除  1已删除',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` varchar(64) DEFAULT '' COMMENT '创建者',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` varchar(32) DEFAULT '' COMMENT '修改者',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='有声书表';
```

审计表：audit_log(id, operate_code, operation_content, is_delete, create_user, update_time, update_user)
```sql
CREATE TABLE `audit_log` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT COMMENT 'id',
  `operate_code` varchar(32) NOT NULL COMMENT '操作代号',
  `operation_content` varchar(512) DEFAULT '' COMMENT '操作说明',
  `is_delete` tinyint(4) DEFAULT 0 COMMENT '是否删除 枚举值： 0 未删除  1已删除',
  `create_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `create_user` varchar(64) DEFAULT '' COMMENT '创建者',
  `update_time` DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
  `update_user` varchar(32) DEFAULT '' COMMENT '修改者',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审计表';
```

# 微服务设计
服务id: online-book-merchant-service
说明：在线图书-商户端服务
技术栈：
- Spring Cloud Gateway
- Spring Boot 3.x
- JDK 21
- 容器：Tomcat
- 数据库：MySQL
- 缓存：Redis
- 消息队列：Kafka


# RESTful API 设计
```
POST   /api/books          # 上架图书
GET    /api/books          # 图书列表查询 (?type=&author=&minPrice=&maxPrice=&keyword=&sort=price_asc)
GET    /api/books/{id}     # 查看详情
PUT    /api/books/{id}     # 更新图书
DELETE /api/books/{id}     # 删除图书
```


# 提示词
## 阶段1-创建工程：online-book-common
```
1.目前的目录： ../docs/online-bookstore，已经推送到了github 仓库，目前的开发分支是：feature/sprint1_jira001，这些我都一i给你做掉完成了。

2.帮我在此目录下，创建一个基于Maven的 java 项目工程: online-book-common 。JDK 使用 21。
这是个java工程，后面是要被springboot工程依赖引入的。引入的核心依赖有：Lombok, Validation

2.项目groupId为：com.xxx , artifactId为 online-book-common

3.请生成标准的maven, springboot项目目录结构，包含 pom.xml 和 application.yml

4.实体类上用Lombok注解，减少代码量

5.项目工程的 src/main/java 下的目录结构：
com/xxx/common/entity/domain    用于存放数据库表对应的javabean实体类，类名和数据库表名一致，下划线转成驼峰命名法。如 AuditLog.java

com/xxx/common/entity/request   用于存放Restful 接口的请求参数实体，类文件命名：xxRequest.java

com/xxx/common/entity/dto  用于存放Restful 接口的请求参数实体，类文件命名：xxDTO.java

com/xxx/common/tools  用于存放各种工具类，如 DatetimeUtils.java

com/xxx/common/annotations 用于存放自定义的注解  
```

## 阶段2-创建工程：oneline-book-merchant-service
```
1.帮我在此目录下，创建一个基于Maven的 Spring Boot 3.x 项目工程: oneline-book-merchant-service。JDK 使用 21。引入的核心依赖有：Spring Web, Lombok, MySQL Driver, springboot-redis-starter, Swagger3(springdoc), mybatis-starter, Mybatis-Plus, Validation, online-book-common

2.项目groupId为：com.xxx , artifactId为 online-book-merchant-service

3.请生成标准的maven, springboot项目目录结构，包含 pom.xml 和 application.yml

4.根据上面的：《数据库表设计》，创建SQL各自的DDL建表语句，放在 src/main/resources/db.migration 目录下。每个表的SQL语句文件名称格式：V0.1__{表名}_DDL.sql

5.数据库使用的是MySQL，使用flyway来控制建表的版本，因此需要在pom.xml里增加flyway, mysql 的依赖；需要在 application.yml中配置flyway，其中关键的 locations: classpath:db.migration

6.ORM框架使用 MyBatis + Mybatis Plus

7.实体类上用Lombok注解，减少代码量

8.项目工程的 src/main/java 下的目录结构：

com/xxx/merchant/config 目前生成WebMvcConfg， KafkaConfig

com/xxx/merchant/filter  目前生成CorsFilter，用于解决前端访问后端接口，跨域问题

com/xxx/merchant/aop    目前生成AuditLogAop，用于Around切面方式，拦截 Service 包下的方法上，含有自定义注解：@AuditLog 的方法：获取方法的入参，耗时，出参，异常。发送到Kafka消息队列。

com/xxx/merchant/mq/kafka/publisher 目前用于存放 AuditLogPublisher

com/xxx/merchant/mq/kafka/consumer 目前用于存放 AuditLogConsumer

com/xxx/merchant/mapper   用于存放每个数据库实体类的 Mybatis-Plus 的Mapper接口，集成自 BaseMapper

com/xxx/merchant/service  生成BookCategoryService 接口 和 BookCategoryServiceImpl实体类，包含上面：《RESTful API 设计》里的业务层逻辑。

com/xxx/merchant/controller 生成 BookCategoryController，包含上面：《RESTful API 设计》里的接口。使用 @Validation校验请求参数，并统一定义API返回接口为包装类 Result<T>。所有的接口请求参数，都封装为Java类，命名格式都为 xxRequest，返回命名格式都是 xxResponse

com/xxx/merchant/handler 生成GlobalExceptionHandler 类，使用 @RestControllerAdvice 捕获运行时异常和校验异常，返回统一的包装类 Result<T>

com/xxx/merchant/exception 存放异常枚举类。目前仅仅只生成下面3个类：

  1.接口： ResponseInfoInterface.java
  public interface ResponseInfoInterface extends Serializable {
      Integer getErrorCode();
      String getErrorMessage();
  }

  2.全局异常枚举类：GlobalErrorEnum.java
  @AllArgsConstructor
  @Getter
  public enum GlobalErrorEnum implements ResponseInfoInterface {
    NOT_AUTHORIZED(40001, "未SSO登录"),


    // 业务异常 40xxx
    SERVICE_REQUEST_ERROR(40100, "服务请求异常"),
    //...


    //角色，权限 402xx
    ROLE_NOT_XXX(40200, "当前用户角色不是XXX，没有权限访问"),
    //...

    // 服务器异常 50xxx
    INTERNAL_ERROR(50000, "服务器异常"),

    ;

    private Integer	errorCode;
    private String	errorMessage;
  }

  3.通用的业务异常类：BizException.java
  @Getter
  public class BizException extends RuntimeException {

      private static final long serialVersionUID = 5118716063914743760L;

      @Getter
      private ResponseInfoInterface exceptionEnum;

      private Object[] errorArgs;

      public BizException() {

      }

      public BizException(final ResponseInfoInterface exceptionEnum) {
          this.exceptionEnum = exceptionEnum;
      }

      public BizException(final ResponseInfoInterface exceptionEnum, final Object[] errorArgs) {
          this(exceptionEnum);
          this.errorArgs = errorArgs;
      }

  }

9.项目工程的 src/main/resources 下的目录结构：
src/main/resources/mapper   存放 MyBatis 的 xxMapper.xml。如 BookMapper.xml
src/main/resources/db.migration  存放flyway管理的DDL、DML语句。如V0.1__book_DDL.sql
src/main/resources/application.yml 存放springboot标准的配置文件
src/main/resources/logback-spring.xml 存放logback-spring.xml 日志配置文件。

10.在 application.yml 中配置MySQL 连接信息和Mybatis-Plus自动分页插件。设置开发环境日志级别为 debug

11.application.yml中的MySQL数据库主机IP:127.0.0.1, Port: 3306, Database: oneline_book_merchant, UserName: root, password:123456
```
