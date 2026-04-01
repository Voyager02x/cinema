/*
 Navicat Premium Data Transfer

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80035
 Source Host           : localhost:3306
 Source Schema         : movie

 Target Server Type    : MySQL
 Target Server Version : 80035
 File Encoding         : 65001

 Date: 11/05/2025 22:01:04
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for admin
-- ----------------------------
DROP TABLE IF EXISTS `admin`;
CREATE TABLE `admin`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '名称',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '管理员信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of admin
-- ----------------------------
INSERT INTO `admin` VALUES (1, 'voyager2', '1', 'Voyager2', 'ADMIN', 'http://localhost:8080/files/download/1741197149560_20210815220427_cf165.jpg');
INSERT INTO `admin` VALUES (2, 'voyager1', '1', 'Voyager1', 'ADMIN', 'http://localhost:8080/files/download/1741199441429_OIP-C.jpg');

-- ----------------------------
-- Table structure for area
-- ----------------------------
DROP TABLE IF EXISTS `area`;
CREATE TABLE `area`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电影区域名',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '电影区域名' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of area
-- ----------------------------
INSERT INTO `area` VALUES (1, '美国');
INSERT INTO `area` VALUES (2, '中国');
INSERT INTO `area` VALUES (4, '日本');
INSERT INTO `area` VALUES (5, '英国');
INSERT INTO `area` VALUES (6, '泰国');
INSERT INTO `area` VALUES (7, '韩国');

-- ----------------------------
-- Table structure for cinema
-- ----------------------------
DROP TABLE IF EXISTS `cinema`;
CREATE TABLE `cinema`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '影院ID',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '影院图',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '影院名',
  `phone` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系电话',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '联系邮箱',
  `address` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '地址',
  `leader` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '负责人',
  `code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '身份证号',
  `certificate` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '营业执照',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '审批状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '影院信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of cinema
-- ----------------------------
INSERT INTO `cinema` VALUES (1, 'http://localhost:8080/files/download/1740914019836_YY002.png', 'CINEMA', '光影星河影城（珠江新城店）', '020-8000 1234', 'zhangweiming@example.com', '广州市天河区珠江新城虚拟路88号数码港大厦5层', '张伟明', '44019919900101445X', 'http://localhost:8080/files/download/1740914028123_yyzz1.jpg', '正常营业');
INSERT INTO `cinema` VALUES (2, 'http://localhost:8080/files/download/1741415129432_YY001.jpg', 'CINEMA', '奇幻星空（海珠店）', '020-6000 5678', 'lihua@example.com', '广州市海珠区新港中路虚拟大厦A座3层', '李娜', '440106198503157221', 'http://localhost:8080/files/download/1741415339361_yyzz1.jpg', '正常营业');
INSERT INTO `cinema` VALUES (3, 'http://localhost:8080/files/download/1741002098903_YY002.png', 'CINEMA', '广州奇幻影院', '020-6000 5679', 'zhangsan@example.com', '广州市海珠区新港中路虚拟大厦5层', '张三', '44010619850317891', NULL, '拒绝通过');

-- ----------------------------
-- Table structure for employee
-- ----------------------------
DROP TABLE IF EXISTS `employee`;
CREATE TABLE `employee`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT 'ID主键',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '名称',
  `sex` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '性别',
  `no` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '工号',
  `age` int(0) NULL DEFAULT NULL COMMENT '年龄',
  `description` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL COMMENT '个人介绍',
  `cinema_id` int(0) NULL DEFAULT NULL COMMENT '影院',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 31 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '员工信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of employee
-- ----------------------------
INSERT INTO `employee` VALUES (1, '1234', '1', 'EMP', '你好我是影院管理', '女', '101', 21, '你好', 2, 'http://localhost:8080/files/download/1742996163053_20200216114523_MNcUz.jpeg');
INSERT INTO `employee` VALUES (20, '1', '123', 'EMP', '你好我是影院管理2', '女', '121', 18, '111', 1, 'http://localhost:8080/files/download/1740851145460_FeEtulxUoAMXZVy.jpg');

-- ----------------------------
-- Table structure for halls
-- ----------------------------
DROP TABLE IF EXISTS `halls`;
CREATE TABLE `halls`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '影厅名称',
  `type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '影厅类型',
  `Cinema_id` int(0) NULL DEFAULT NULL COMMENT '影院ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '影厅信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of halls
-- ----------------------------
INSERT INTO `halls` VALUES (2, '一号影厅', '普通', 1);
INSERT INTO `halls` VALUES (3, '第二影厅', '普通', 2);
INSERT INTO `halls` VALUES (4, '二号影厅', '普通', 1);
INSERT INTO `halls` VALUES (5, '三号影厅', '4IMAX', 1);
INSERT INTO `halls` VALUES (6, '第三影厅', '4IMAX', 2);
INSERT INTO `halls` VALUES (7, '第一影厅', '普通', 2);
INSERT INTO `halls` VALUES (8, '第四影厅', '3IMAX', 2);
INSERT INTO `halls` VALUES (9, '第五影厅', '2IMAX', 2);
INSERT INTO `halls` VALUES (10, '四号影厅', '普通', 1);

-- ----------------------------
-- Table structure for movies
-- ----------------------------
DROP TABLE IF EXISTS `movies`;
CREATE TABLE `movies`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电影名',
  `EngName` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电影英语名',
  `start` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '上映时间',
  `time` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电影时长',
  `type_ids` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '类型IDs',
  `language` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '语言类型',
  `content` varchar(2555) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电影简介',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电影封面',
  `employ` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '制作公司',
  `area_id` int(0) NULL DEFAULT NULL COMMENT '区域ID',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电影状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '电影信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of movies
-- ----------------------------
INSERT INTO `movies` VALUES (1, '黑客帝国', 'The Matrix', '2000-01-14', '136', '[1,7]', '法语', '不久的将来，网络黑客尼奥（基奴李维斯 饰）对这个看似正常的现实世界产生了怀疑。他结识了黑客崔妮蒂（凯莉·安·摩丝 饰），并见到了黑客组织的首领墨菲斯（劳伦斯·菲什伯恩 饰）。墨菲斯告诉他，现实世界其实是由一个名叫“母体”的计算机人工智能系统控制，人们就像他们饲养的动物，没有自由和思想，而尼奥就是能够拯救人类的救世主。\n　　可是，救赎之路从来都不会一帆风顺，到底哪里才是真实的世界？如何才能打败那些超人一样的特勤？尼奥是不是人类的希望？这是黑客的帝国，程序和代码欢迎大家的到来。', 'http://localhost:8080/files/download/1741002328168_hkdg.jpg', '华纳兄弟公司', 1, '待上映');
INSERT INTO `movies` VALUES (3, '哪吒之魔童闹海', 'Ne Zha 2', '2025-01-29', '144', '[3,2]', '普通话', '天劫之后，哪吒（吕艳婷配音）、敖丙（瀚墨配音）的灵魂虽保住了，但没有肉身很快会魂飞魄散。太乙真人（张珈铭配音）打算用七色宝莲给二人重塑肉身。但是在重塑肉身的过程中却遇到重重困难，哪吒、敖丙的命运将迎来更多挑战 [3]。申公豹（杨卫配音）放出被囚的四龙王，东海龙王敖光显出人形，并表示“我若出战，就让陈塘关鸡犬不留”，哪吒为了守卫陈塘关将与四海龙王大打出手。', 'http://localhost:8080/files/download/1741023315352_nz.jpg', '成都可可豆动画影视有限公司、成都光线动画有限公司、成都自在境界文化传媒有限公司', 2, '已上映');
INSERT INTO `movies` VALUES (5, '肖申克的救赎', 'The Shawshank Redemption', '1994-09-10', '137', '[3]', '英语', '该片改编自斯蒂芬·埃德温·金1982年的中篇小说《肖申克的救赎》，主要讲述了银行家安迪因被误判为枪杀妻子及其情人的罪名入狱后，他不动声色、步步为营地谋划自我拯救并最终成功越狱，重获自由的故事。', 'http://localhost:8080/files/download/1741082274552_xxkdjs.jpg', '华纳家庭视频公司', 1, '已上映');
INSERT INTO `movies` VALUES (6, '阿甘正传', 'Forrest Gump', '1994-06-23', '147', '[3,6]', '英语', '《阿甘正传》改编自美国作家温斯顿·格鲁姆于1986年出版的同名小说，讲述了智商只有75的阿甘如何凭借纯真善良和坚持不懈的精神，从童年的欺凌中跑出一条人生道路，成为大学橄榄球明星、越战英雄，经历多次与挚爱珍妮的悲欢离合，无意中参与重大历史事件，最终成为成功的企业家和父亲，展现了一个普通人在非凡时代背景下的非凡人生旅程。', 'http://localhost:8080/files/download/1741090785950_agzz.jpg', '派拉蒙影业', 1, '已上映');
INSERT INTO `movies` VALUES (7, '当幸福来敲门', 'The Pursuit of Happyness', '2008-01-17', '117', '[3]', '英语', '克里斯•加纳（威尔·史密斯 Will Smith 饰）用尽全部积蓄买下了高科技治疗仪，到处向医院推销，可是价格高昂，接受的人不多。就算他多努力都无法提供一个良好的生活环境给妻儿，妻子（桑迪·牛顿 Thandie Newton 饰）最终选择离开家。从此他带着儿子克里斯托夫（贾登·史密斯 Jaden Smith 饰）相依为命。克里斯好不容易争取回来一个股票投资公司实习的机会，就算没有报酬，成功机会只有百分之五，他仍努力奋斗，儿子是他的力量。他看尽白眼，与儿子躲在地铁站里的公共厕所里，住在教堂的收容所里…… 他坚信，幸福明天就会来临', 'http://localhost:8080/files/download/1741091042294_dxflqm.jpg', '哥伦比亚影业公司', 1, '已上映');
INSERT INTO `movies` VALUES (8, '寻梦环游记', 'Coco', '2017-11-24', '105', '[10,11,9]', '英语', '热爱音乐的米格尔（安东尼·冈萨雷兹 Anthony Gonzalez 配音）不幸地出生在一个视音乐为洪水猛兽的大家庭之中，一家人只盼着米格尔快快长大，好继承家里传承了数代的制鞋产业。一年一度的亡灵节即将来临，每逢这一天，去世的亲人们的魂魄便可凭借着摆在祭坛上的照片返回现世和生者团圆。\n　　在一场意外中，米格尔竟然穿越到了亡灵国度之中，在太阳升起之前，他必须得到一位亲人的祝福，否则就将会永远地留在这个世界里。米格尔决定去寻找已故的歌神德拉库斯（本杰明·布拉特 Benjamin Bratt 配音），因为他很有可能就是自己的祖父。途中，米格尔邂逅了落魄乐手埃克托（盖尔·加西亚·贝纳尔 Gael García Bernal 配音），也渐渐发现了德拉库斯隐藏已久的秘密。', 'http://localhost:8080/files/download/1741091570701_coco.jpg', 'Cinecolor Films（智利） Forum Hungary （匈牙利） Walt Disney Studios Japan （日本） Walt Disney Studios Motion Pictures', 1, '已上映');
INSERT INTO `movies` VALUES (9, '天空之城', '天空之城', '1982-05-01', '125', '[9,10]', '日语', '因为希达身上有找寻拉普达帝国的重要物件飞行石，军方和海盗两帮人马都在追杀希达。巴鲁带着希达一起逃亡，最终都没有逃出军方的手中，希达被军队掳走了。\n为救朋友，只能选择与海盗合作。巴鲁与海盗成功救出了希达，同时，他们也发现了军方的邪恶计划。', 'http://localhost:8080/files/download/1741091774390_tkzc.jpg', '吉卜力工作室、德间书店', 4, '已上映');
INSERT INTO `movies` VALUES (10, '美国队长4新世界秩序', 'Captain America: Brave New World', '2025-02-14', '119', '[1,7]', '英语', '能够展翅高飞的猎鹰山姆·威尔逊（安东尼·麦凯 Anthony Mackie 饰）受史蒂夫·罗杰斯的信任所托，接过盾牌，正式成为美国队长。在与美国总统撒迪厄斯·罗斯（哈里森·福特 Harrison Ford 饰）会面后，山姆发现自己被卷入了一场国际事件。他必须赶在真正的幕后黑手让全世界陷入混乱之前查明真相，揭露这起波及全球的阴谋。', 'http://localhost:8080/files/download/1741092034366_mgdz4.jpg', '漫威影业', 1, '已上映');
INSERT INTO `movies` VALUES (11, '毒液：最后一舞', 'Venom: The Last Dance', '2024-10-23', '109', '[1,7]', '英语', '毒液和埃迪（汤姆·哈迪 Tom Hardy 饰）迎来至暗时刻。一边是人类神秘组织的穷追猛打，一边是外星共生体大军入侵地球，他们一心同体，花式解锁海陆空作战新形态。面对两边的疯狂追捕，这对亡命搭档将被迫做出毁灭性决定，为他们的最后一舞拉下帷幕', 'http://localhost:8080/files/download/1741092321823_dy.jpg', '漫威', 1, '已上映');

-- ----------------------------
-- Table structure for order
-- ----------------------------
DROP TABLE IF EXISTS `order`;
CREATE TABLE `order`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '订单主键ID',
  `user_id` int(0) NULL DEFAULT NULL COMMENT '用户ID',
  `schedule_id` int(0) NULL DEFAULT NULL COMMENT '排片ID',
  `cinema_id` int(0) NULL DEFAULT NULL COMMENT '影院ID',
  `seat_ids` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '座位IDs',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '订单状态',
  `createTime` datetime(0) NULL DEFAULT NULL COMMENT '创建时间',
  `amount` decimal(10, 2) NULL DEFAULT NULL COMMENT '支付金额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of order
-- ----------------------------
INSERT INTO `order` VALUES (8, 2, 7, 2, 'C6', '已取票', '2025-03-26 00:39:35', 54.00);
INSERT INTO `order` VALUES (9, 2, 9, 2, 'C7,C8', '已取票', '2025-03-26 00:40:39', 91.56);
INSERT INTO `order` VALUES (10, 3, 4, 1, 'E8,E7,F7,F8', '已取票', '2025-03-26 00:51:11', 226.80);
INSERT INTO `order` VALUES (11, 9, 3, 2, 'A4,A6,A7,A8', '已取票', '2025-03-26 01:03:48', 316.00);
INSERT INTO `order` VALUES (12, 2, 1, 2, 'A7,A8', '已取票', '2025-03-26 19:24:26', 86.00);
INSERT INTO `order` VALUES (13, 2, 4, 1, 'B6,B5', '已取票', '2025-03-28 03:50:00', 113.40);
INSERT INTO `order` VALUES (14, 2, 4, 1, 'A6', '已取票', '2025-03-28 12:37:49', 56.70);
INSERT INTO `order` VALUES (15, 2, 4, 1, 'A5,A4', '待取票', '2025-03-28 23:14:13', 113.40);
INSERT INTO `order` VALUES (16, 2, 4, 1, 'A3,B3,B4', '待取票', '2025-03-28 23:15:20', 170.10);
INSERT INTO `order` VALUES (17, 2, 6, 2, 'B7,B6,A6,A7', '待取票', '2025-03-28 23:17:35', 183.60);
INSERT INTO `order` VALUES (18, 2, 8, 2, 'A7,A8,B7,B8', '待取票', '2025-03-29 01:37:50', 216.00);
INSERT INTO `order` VALUES (19, 2, 4, 1, 'C6,C5', '待取票', '2025-03-29 10:28:18', 113.40);
INSERT INTO `order` VALUES (20, 2, 4, 1, 'D6,D5', '待取票', '2025-05-11 16:07:50', 113.40);

-- ----------------------------
-- Table structure for schedule
-- ----------------------------
DROP TABLE IF EXISTS `schedule`;
CREATE TABLE `schedule`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `movies_id` int(0) NULL DEFAULT NULL COMMENT '电影ID',
  `halls_id` int(0) NULL DEFAULT NULL COMMENT '影厅ID',
  `price` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '票价',
  `start` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '开始时间',
  `end` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '结束时间',
  `cinema_id` int(0) NULL DEFAULT NULL COMMENT '影院ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 12 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '排片计划表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of schedule
-- ----------------------------
INSERT INTO `schedule` VALUES (1, 8, 6, '43', '2025-03-13 02:00', '2025-03-13 04:00', 2);
INSERT INTO `schedule` VALUES (3, 10, 7, '79', '2025-03-11 00:00', '2025-03-11 02:00', 2);
INSERT INTO `schedule` VALUES (4, 10, 4, '56.7', '2025-03-05 01:00', '2025-03-05 03:00', 1);
INSERT INTO `schedule` VALUES (5, 10, 6, '45', '2025-03-21 00:00', '2025-03-21 02:00', 2);
INSERT INTO `schedule` VALUES (6, 9, 8, '45.9', '2025-03-05 00:00', '2025-03-05 02:00', 2);
INSERT INTO `schedule` VALUES (7, 5, 7, '54', '2025-03-27 00:00', '2025-03-27 02:00', 2);
INSERT INTO `schedule` VALUES (8, 3, 7, '54', '2025-03-12 00:00', '2025-03-12 02:00', 2);
INSERT INTO `schedule` VALUES (9, 6, 9, '45.78', '2025-03-06 00:00', '2025-03-06 02:00', 2);
INSERT INTO `schedule` VALUES (10, 8, 10, '45', '2025-03-05 00:00', '2025-03-05 02:00', 1);
INSERT INTO `schedule` VALUES (11, 3, 8, '68', '2025-03-28 12:40', '2025-03-28 14:59', 2);

-- ----------------------------
-- Table structure for seat
-- ----------------------------
DROP TABLE IF EXISTS `seat`;
CREATE TABLE `seat`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键ID',
  `schedule_id` int(0) NULL DEFAULT NULL COMMENT '放映ID',
  `row` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '行号',
  `col` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '列号',
  `status` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '座位状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 151 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of seat
-- ----------------------------
INSERT INTO `seat` VALUES (30, 6, 'D', '6', 'SOLD');
INSERT INTO `seat` VALUES (68, 10, 'C', '1', 'SOLD');
INSERT INTO `seat` VALUES (69, 10, 'C', '2', 'SOLD');
INSERT INTO `seat` VALUES (70, 10, 'C', '3', 'SOLD');
INSERT INTO `seat` VALUES (71, 10, 'C', '4', 'SOLD');
INSERT INTO `seat` VALUES (72, 10, 'C', '5', 'SOLD');
INSERT INTO `seat` VALUES (73, 10, 'C', '6', 'SOLD');
INSERT INTO `seat` VALUES (74, 10, 'C', '7', 'SOLD');
INSERT INTO `seat` VALUES (75, 10, 'C', '8', 'SOLD');
INSERT INTO `seat` VALUES (76, 10, 'D', '8', 'SOLD');
INSERT INTO `seat` VALUES (77, 10, 'D', '7', 'SOLD');
INSERT INTO `seat` VALUES (78, 10, 'D', '6', 'SOLD');
INSERT INTO `seat` VALUES (79, 10, 'D', '5', 'SOLD');
INSERT INTO `seat` VALUES (80, 10, 'D', '4', 'SOLD');
INSERT INTO `seat` VALUES (81, 10, 'D', '3', 'SOLD');
INSERT INTO `seat` VALUES (82, 10, 'D', '3', 'SOLD');
INSERT INTO `seat` VALUES (83, 10, 'D', '2', 'SOLD');
INSERT INTO `seat` VALUES (84, 10, 'D', '2', 'SOLD');
INSERT INTO `seat` VALUES (85, 10, 'D', '1', 'SOLD');
INSERT INTO `seat` VALUES (86, 10, 'E', '1', 'SOLD');
INSERT INTO `seat` VALUES (87, 10, 'E', '2', 'SOLD');
INSERT INTO `seat` VALUES (88, 10, 'E', '3', 'SOLD');
INSERT INTO `seat` VALUES (89, 10, 'E', '4', 'SOLD');
INSERT INTO `seat` VALUES (90, 10, 'E', '5', 'SOLD');
INSERT INTO `seat` VALUES (91, 10, 'E', '6', 'SOLD');
INSERT INTO `seat` VALUES (92, 10, 'E', '7', 'SOLD');
INSERT INTO `seat` VALUES (93, 10, 'E', '8', 'SOLD');
INSERT INTO `seat` VALUES (94, 10, 'F', '1', 'SOLD');
INSERT INTO `seat` VALUES (95, 10, 'F', '2', 'SOLD');
INSERT INTO `seat` VALUES (96, 10, 'F', '3', 'SOLD');
INSERT INTO `seat` VALUES (97, 10, 'F', '4', 'SOLD');
INSERT INTO `seat` VALUES (98, 10, 'F', '5', 'SOLD');
INSERT INTO `seat` VALUES (99, 6, 'F', '1', 'SOLD');
INSERT INTO `seat` VALUES (100, 4, 'A', '7', 'SOLD');
INSERT INTO `seat` VALUES (101, 4, 'A', '8', 'SOLD');
INSERT INTO `seat` VALUES (102, 4, 'B', '8', 'SOLD');
INSERT INTO `seat` VALUES (103, 4, 'B', '7', 'SOLD');
INSERT INTO `seat` VALUES (104, 7, 'B', '8', 'SOLD');
INSERT INTO `seat` VALUES (105, 7, 'A', '8', 'SOLD');
INSERT INTO `seat` VALUES (106, 7, 'A', '7', 'SOLD');
INSERT INTO `seat` VALUES (107, 7, 'A', '7', 'SOLD');
INSERT INTO `seat` VALUES (108, 7, 'B', '7', 'SOLD');
INSERT INTO `seat` VALUES (109, 7, 'C', '8', 'SOLD');
INSERT INTO `seat` VALUES (110, 7, 'C', '8', 'SOLD');
INSERT INTO `seat` VALUES (111, 7, 'C', '7', 'SOLD');
INSERT INTO `seat` VALUES (112, 7, 'A', '6', 'SOLD');
INSERT INTO `seat` VALUES (113, 7, 'B', '6', 'SOLD');
INSERT INTO `seat` VALUES (114, 7, 'C', '6', 'SOLD');
INSERT INTO `seat` VALUES (115, 9, 'C', '7', 'SOLD');
INSERT INTO `seat` VALUES (116, 9, 'C', '8', 'SOLD');
INSERT INTO `seat` VALUES (117, 4, 'C', '7', 'SOLD');
INSERT INTO `seat` VALUES (118, 4, 'C', '8', 'SOLD');
INSERT INTO `seat` VALUES (119, 4, 'D', '8', 'SOLD');
INSERT INTO `seat` VALUES (120, 4, 'D', '7', 'SOLD');
INSERT INTO `seat` VALUES (121, 4, 'E', '8', 'SOLD');
INSERT INTO `seat` VALUES (122, 4, 'E', '7', 'SOLD');
INSERT INTO `seat` VALUES (123, 4, 'F', '7', 'SOLD');
INSERT INTO `seat` VALUES (124, 4, 'F', '8', 'SOLD');
INSERT INTO `seat` VALUES (125, 3, 'A', '4', 'SOLD');
INSERT INTO `seat` VALUES (126, 3, 'A', '6', 'SOLD');
INSERT INTO `seat` VALUES (127, 3, 'A', '7', 'SOLD');
INSERT INTO `seat` VALUES (128, 3, 'A', '8', 'SOLD');
INSERT INTO `seat` VALUES (129, 1, 'A', '7', 'SOLD');
INSERT INTO `seat` VALUES (130, 1, 'A', '8', 'SOLD');
INSERT INTO `seat` VALUES (131, 4, 'B', '6', 'SOLD');
INSERT INTO `seat` VALUES (132, 4, 'B', '5', 'SOLD');
INSERT INTO `seat` VALUES (133, 4, 'A', '6', 'SOLD');
INSERT INTO `seat` VALUES (134, 4, 'A', '5', 'SOLD');
INSERT INTO `seat` VALUES (135, 4, 'A', '4', 'SOLD');
INSERT INTO `seat` VALUES (136, 4, 'A', '3', 'SOLD');
INSERT INTO `seat` VALUES (137, 4, 'B', '3', 'SOLD');
INSERT INTO `seat` VALUES (138, 4, 'B', '4', 'SOLD');
INSERT INTO `seat` VALUES (139, 6, 'B', '7', 'SOLD');
INSERT INTO `seat` VALUES (140, 6, 'B', '6', 'SOLD');
INSERT INTO `seat` VALUES (141, 6, 'A', '6', 'SOLD');
INSERT INTO `seat` VALUES (142, 6, 'A', '7', 'SOLD');
INSERT INTO `seat` VALUES (143, 8, 'A', '7', 'SOLD');
INSERT INTO `seat` VALUES (144, 8, 'A', '8', 'SOLD');
INSERT INTO `seat` VALUES (145, 8, 'B', '7', 'SOLD');
INSERT INTO `seat` VALUES (146, 8, 'B', '8', 'SOLD');
INSERT INTO `seat` VALUES (147, 4, 'C', '6', 'SOLD');
INSERT INTO `seat` VALUES (148, 4, 'C', '5', 'SOLD');
INSERT INTO `seat` VALUES (149, 4, 'D', '6', 'SOLD');
INSERT INTO `seat` VALUES (150, 4, 'D', '5', 'SOLD');

-- ----------------------------
-- Table structure for type
-- ----------------------------
DROP TABLE IF EXISTS `type`;
CREATE TABLE `type`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '主键 ID',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '类型名称',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '电影分类表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of type
-- ----------------------------
INSERT INTO `type` VALUES (1, '动作');
INSERT INTO `type` VALUES (2, '喜剧');
INSERT INTO `type` VALUES (3, '剧情');
INSERT INTO `type` VALUES (4, '纪录片');
INSERT INTO `type` VALUES (5, '恐怖');
INSERT INTO `type` VALUES (6, '爱情');
INSERT INTO `type` VALUES (7, '科幻');
INSERT INTO `type` VALUES (9, '动画');
INSERT INTO `type` VALUES (10, '奇幻');
INSERT INTO `type` VALUES (11, '音乐');
INSERT INTO `type` VALUES (12, '冒险');

-- ----------------------------
-- Table structure for user
-- ----------------------------
DROP TABLE IF EXISTS `user`;
CREATE TABLE `user`  (
  `id` int(0) NOT NULL AUTO_INCREMENT COMMENT '用户ID',
  `username` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '密码',
  `name` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '用户名',
  `role` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '角色',
  `sex` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '性别',
  `email` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '邮箱',
  `phone` varchar(11) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '电话',
  `avatar` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '头像',
  `description` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NULL DEFAULT NULL COMMENT '个人简介',
  `balance` decimal(10, 2) NULL DEFAULT NULL COMMENT '账号余额',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_unicode_ci COMMENT = '用户信息' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of user
-- ----------------------------
INSERT INTO `user` VALUES (1, 'test1', '11', '你好我是用户', 'USER', '女', '123@qq.com', '14256819167', 'http://localhost:8080/files/download/1741195705440_20200216114523_MNcUz.jpeg', '你好我是用户', 5200.00);
INSERT INTO `user` VALUES (2, '2', '1', '我是用户', 'USER', '女', '1243', '1324', 'http://localhost:8080/files/download/1741456537174_20230319224952_e290a.jpeg', '2134', 6232.94);
INSERT INTO `user` VALUES (3, '234', 'user', '124', 'USER', '女', NULL, NULL, 'http://localhost:8080/files/download/1742921316357_20210815220427_cf165.jpg', '哈哈哈哈测试用户', 673.20);
INSERT INTO `user` VALUES (4, '132', '1', '测试用户', 'USER', NULL, NULL, NULL, NULL, NULL, 0.00);
INSERT INTO `user` VALUES (5, '1111', '1', '测试注册', 'USER', NULL, NULL, NULL, NULL, NULL, 0.00);
INSERT INTO `user` VALUES (6, '11', '1', '测试注册', 'USER', NULL, NULL, NULL, NULL, NULL, 0.00);
INSERT INTO `user` VALUES (9, '1', '1', '1', 'USER', NULL, NULL, NULL, NULL, NULL, 184.00);

SET FOREIGN_KEY_CHECKS = 1;
