package com.vben.admin.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class MenuService {

    // Mock menu data based on the original TypeScript code
    private final Map<String, Object> mockMenuList = createMockMenuList();
    private final Map<String, List<Map<String, Object>>> userMenus = createUserMenus();
    private final Map<String, String> nameMap = new HashMap<>();
    private final Map<String, String> pathMap = new HashMap<>();

    public List<Map<String, Object>> getUserMenus(String username) {
        return userMenus.getOrDefault(username, List.of());
    }

    public List<Map<String, Object>> getSystemMenuList() {
        return (List<Map<String, Object>>) mockMenuList.get("menuList");
    }

    public boolean isNameExists(String name, String id) {
        if (nameMap.isEmpty()) {
            buildNameMap((List<Map<String, Object>>) mockMenuList.get("menuList"));
        }
        return nameMap.containsKey(name) && (id == null || !nameMap.get(name).equals(id));
    }

    public boolean isPathExists(String path, String id) {
        if (pathMap.isEmpty()) {
            buildPathMap((List<Map<String, Object>>) mockMenuList.get("menuList"));
        }
        return pathMap.containsKey(path) && (id == null || !pathMap.get(path).equals(id));
    }

    private void buildNameMap(List<Map<String, Object>> menus) {
        for (Map<String, Object> menu : menus) {
            nameMap.put((String) menu.get("name"), String.valueOf(menu.get("id")));
            if (menu.containsKey("children")) {
                buildNameMap((List<Map<String, Object>>) menu.get("children"));
            }
        }
    }

    private void buildPathMap(List<Map<String, Object>> menus) {
        pathMap.put("/", "0");
        for (Map<String, Object> menu : menus) {
            pathMap.put((String) menu.get("path"), String.valueOf(menu.get("id")));
            if (menu.containsKey("children")) {
                buildPathMap((List<Map<String, Object>>) menu.get("children"));
            }
        }
    }

    private Map<String, Object> createMockMenuList() {
        Map<String, Object> result = new HashMap<>();
        List<Map<String, Object>> menuList = Arrays.asList(
            createMenu(1, "Workspace", "/workspace", "menu", 1, "carbon:workspace",
                "/dashboard/workspace/index", createMeta("carbon:workspace", "page.dashboard.workspace", true, 0)),
            createSystemMenu(),
            createProjectMenu(),
            createMenu(10, "About", "/about", "menu", 1, "lucide:copyright",
                "_core/about/index", createMeta("lucide:copyright", "demos.vben.about", false, 9999))
        );
        result.put("menuList", menuList);
        return result;
    }

    private Map<String, Object> createSystemMenu() {
        return createMenu(2, "System", "/system", "catalog", 1, "carbon:settings", null,
            createMeta("carbon:settings", "system.title", false, 9997),
            Arrays.asList(
                createMenu(201, "SystemMenu", "/system/menu", "menu", 1, "carbon:menu",
                    "/system/menu/list", createMeta("carbon:menu", "system.menu.title", false, 0),
                    Arrays.asList(
                        createMenu(20101, "SystemMenuCreate", null, "button", 1, null, null,
                            createMeta(null, "common.create", false, 0)),
                        createMenu(20102, "SystemMenuEdit", null, "button", 1, null, null,
                            createMeta(null, "common.edit", false, 0)),
                        createMenu(20103, "SystemMenuDelete", null, "button", 1, null, null,
                            createMeta(null, "common.delete", false, 0))
                    )),
                createMenu(202, "SystemDept", "/system/dept", "menu", 1, "carbon:container-services",
                    "/system/dept/list", createMeta("carbon:container-services", "system.dept.title", false, 0),
                    Arrays.asList(
                        createMenu(20401, "SystemDeptCreate", null, "button", 1, null, null,
                            createMeta(null, "common.create", false, 0)),
                        createMenu(20402, "SystemDeptEdit", null, "button", 1, null, null,
                            createMeta(null, "common.edit", false, 0)),
                        createMenu(20403, "SystemDeptDelete", null, "button", 1, null, null,
                            createMeta(null, "common.delete", false, 0))
                    ))
            ));
    }

    private Map<String, Object> createProjectMenu() {
        return createMenu(9, "Project", "/vben-admin", "catalog", 1, "carbon:data-center", null,
            createMeta("carbon:data-center", "demos.vben.title", false, 9998),
            Arrays.asList(
                createMenu(901, "VbenDocument", "/vben-admin/document", "embedded", 1, "carbon:book",
                    "IFrameView", createMeta("carbon:book", "demos.vben.document", false, 0)),
                createMenu(902, "VbenGithub", "/vben-admin/github", "link", 1, "carbon:logo-github",
                    "IFrameView", createMeta("carbon:logo-github", "Github", false, 0)),
                createMenu(903, "VbenAntdv", "/vben-admin/antdv", "link", 0, "carbon:hexagon-vertical-solid",
                    "IFrameView", createMeta("carbon:hexagon-vertical-solid", "demos.vben.antdv", false, 0))
            ));
    }

    private Map<String, Object> createMenu(int id, String name, String path, String type, int status,
                                          String icon, String component, Map<String, Object> meta) {
        return createMenu(id, name, path, type, status, icon, component, meta, null);
    }

    private Map<String, Object> createMenu(int id, String name, String path, String type, int status,
                                          String icon, String component, Map<String, Object> meta,
                                          List<Map<String, Object>> children) {
        Map<String, Object> menu = new HashMap<>();
        menu.put("id", id);
        menu.put("name", name);
        if (path != null) menu.put("path", path);
        menu.put("type", type);
        menu.put("status", status);
        if (icon != null) menu.put("icon", icon);
        if (component != null) menu.put("component", component);
        if (meta != null) menu.put("meta", meta);
        if (children != null && !children.isEmpty()) menu.put("children", children);
        return menu;
    }

    private Map<String, Object> createMeta(String icon, String title, boolean affixTab, int order) {
        Map<String, Object> meta = new HashMap<>();
        if (icon != null) meta.put("icon", icon);
        meta.put("title", title);
        if (affixTab) meta.put("affixTab", true);
        meta.put("order", order);
        return meta;
    }

    private Map<String, List<Map<String, Object>>> createUserMenus() {
        Map<String, List<Map<String, Object>>> userMenus = new HashMap<>();
        
        // Dashboard menu common to all users
        List<Map<String, Object>> dashboardMenus = Arrays.asList(
            createMenu(-1, "Dashboard", "/dashboard", "catalog", 1, null, null,
                createMeta(null, "page.dashboard.title", false, -1),
                Arrays.asList(
                    createMenu(0, "Analytics", "/analytics", "menu", 1, null,
                        "/dashboard/analytics/index", createMeta(null, "page.dashboard.analytics", true, 0)),
                    createMenu(0, "Workspace", "/workspace", "menu", 1, null,
                        "/dashboard/workspace/index", createMeta(null, "page.dashboard.workspace", false, 0))
                ))
        );

        userMenus.put("vben", dashboardMenus);
        userMenus.put("admin", dashboardMenus);
        userMenus.put("jack", dashboardMenus);

        return userMenus;
    }
}
