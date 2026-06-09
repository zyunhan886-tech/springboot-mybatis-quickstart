# springboot-mybatis-quickstart

This is a simple Spring Boot + MyBatis quickstart project.

The project connects to a MySQL database and uses MyBatis to operate data, including:

* insert data
* delete data
* update data
* select data


## MyBatis SQL Configuration

In MyBatis, SQL can be written in two ways:

### Method 1: Use annotations

Write SQL directly in the Mapper interface.

Example:

```java
@Select("select * from user")
List<User> findAll();
```

### Method 2: Use XML configuration file

Write SQL in the XML mapper file.

Example:

```xml
<select id="findAll" resultType="com.yunhan.pojo.User">
    select * from user
</select>
```

## Purpose

This project is mainly used to practice how Spring Boot integrates with MyBatis and how to complete basic CRUD operations with a database.
