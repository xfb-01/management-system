const modules = {
  colleges: {
    title: "学院管理",
    fields: [
      { name: "code", label: "学院编号", required: true },
      { name: "name", label: "学院名称", required: true },
      { name: "shortName", label: "学院简称" },
      { name: "leader", label: "负责人" },
      { name: "phone", label: "联系电话" },
      { name: "address", label: "办公地址" },
      { name: "status", label: "状态", type: "select" },
      { name: "remark", label: "备注", type: "textarea" }
    ],
    columns: [
      { key: "id", label: "ID" },
      { key: "code", label: "编号" },
      { key: "name", label: "名称" },
      { key: "shortName", label: "简称" },
      { key: "leader", label: "负责人" },
      { key: "status", label: "状态" }
    ]
  },
  majors: {
    title: "专业管理",
    fields: [
      { name: "code", label: "专业编号", required: true },
      { name: "name", label: "专业名称", required: true },
      { name: "collegeId", label: "所属学院ID", type: "number", required: true },
      { name: "manager", label: "负责人" },
      { name: "educationLevel", label: "培养层次" },
      { name: "lengthOfSchooling", label: "学制", type: "number" },
      { name: "status", label: "状态", type: "select" },
      { name: "remark", label: "备注", type: "textarea" }
    ],
    columns: [
      { key: "id", label: "ID" },
      { key: "code", label: "编号" },
      { key: "name", label: "名称" },
      { key: "collegeId", label: "学院ID" },
      { key: "educationLevel", label: "层次" },
      { key: "status", label: "状态" }
    ]
  },
  classes: {
    title: "班级管理",
    fields: [
      { name: "code", label: "班级编号", required: true },
      { name: "name", label: "班级名称", required: true },
      { name: "collegeId", label: "所属学院ID", type: "number", required: true },
      { name: "majorId", label: "所属专业ID", type: "number", required: true },
      { name: "grade", label: "年级" },
      { name: "headTeacher", label: "班主任" },
      { name: "studentCount", label: "学生人数", type: "number" },
      { name: "status", label: "状态", type: "select" },
      { name: "remark", label: "备注", type: "textarea" }
    ],
    columns: [
      { key: "id", label: "ID" },
      { key: "code", label: "编号" },
      { key: "name", label: "名称" },
      { key: "collegeId", label: "学院ID" },
      { key: "majorId", label: "专业ID" },
      { key: "grade", label: "年级" },
      { key: "status", label: "状态" }
    ]
  }
};

let currentModule = "colleges";
let currentRows = [];

const moduleTitle = document.querySelector("#moduleTitle");
const summary = document.querySelector("#summary");
const keyword = document.querySelector("#keyword");
const recordForm = document.querySelector("#recordForm");
const formFields = document.querySelector("#formFields");
const tableHead = document.querySelector("#tableHead");
const tableBody = document.querySelector("#tableBody");
const rowCount = document.querySelector("#rowCount");
const message = document.querySelector("#message");

function setMessage(text, isError = false) {
  message.textContent = text;
  message.classList.toggle("error", isError);
}

async function requestJson(url, options = {}) {
  const response = await fetch(url, {
    headers: { "Content-Type": "application/json" },
    ...options
  });
  if (!response.ok) {
    const error = await response.json().catch(() => ({ message: "请求失败" }));
    throw new Error(error.message || "请求失败");
  }
  if (response.status === 204) {
    return null;
  }
  return response.json();
}

function createInput(field) {
  if (field.type === "select") {
    const select = document.createElement("select");
    select.name = field.name;
    ["0", "1"].forEach(value => {
      const option = document.createElement("option");
      option.value = value;
      option.textContent = value === "0" ? "启用" : "停用";
      select.appendChild(option);
    });
    return select;
  }
  if (field.type === "textarea") {
    const textarea = document.createElement("textarea");
    textarea.name = field.name;
    return textarea;
  }
  const input = document.createElement("input");
  input.name = field.name;
  input.type = field.type || "text";
  if (field.type === "number") {
    input.min = "1";
  }
  return input;
}

function renderForm() {
  formFields.replaceChildren();
  modules[currentModule].fields.forEach(field => {
    const label = document.createElement("label");
    label.className = "field";
    label.textContent = field.label;
    const input = createInput(field);
    input.required = Boolean(field.required);
    label.appendChild(input);
    formFields.appendChild(label);
  });
}

function renderTable() {
  const headerRow = document.createElement("tr");
  modules[currentModule].columns.forEach(column => {
    const th = document.createElement("th");
    th.textContent = column.label;
    headerRow.appendChild(th);
  });
  const actionTh = document.createElement("th");
  actionTh.textContent = "操作";
  headerRow.appendChild(actionTh);
  tableHead.replaceChildren(headerRow);

  tableBody.replaceChildren();
  if (currentRows.length === 0) {
    const row = document.createElement("tr");
    const cell = document.createElement("td");
    cell.className = "empty";
    cell.colSpan = modules[currentModule].columns.length + 1;
    cell.textContent = "暂无数据";
    row.appendChild(cell);
    tableBody.appendChild(row);
    rowCount.textContent = "0 条";
    return;
  }

  currentRows.forEach(row => {
    const tr = document.createElement("tr");
    modules[currentModule].columns.forEach(column => {
      const td = document.createElement("td");
      td.textContent = formatValue(column.key, row[column.key]);
      tr.appendChild(td);
    });
    const actionCell = document.createElement("td");
    const actions = document.createElement("div");
    actions.className = "row-actions";
    const editButton = document.createElement("button");
    editButton.className = "compact";
    editButton.type = "button";
    editButton.textContent = "编辑";
    editButton.addEventListener("click", () => fillForm(row));
    const deleteButton = document.createElement("button");
    deleteButton.className = "danger compact";
    deleteButton.type = "button";
    deleteButton.textContent = "删除";
    deleteButton.addEventListener("click", () => deleteRow(row.id));
    actions.append(editButton, deleteButton);
    actionCell.appendChild(actions);
    tr.appendChild(actionCell);
    tableBody.appendChild(tr);
  });
  rowCount.textContent = `${currentRows.length} 条`;
}

function formatValue(key, value) {
  if (key === "status") {
    return value === "1" ? "停用" : "启用";
  }
  return value == null || value === "" ? "-" : String(value);
}

async function loadSummary() {
  const data = await requestJson("/api/summary");
  summary.replaceChildren();
  Object.entries(modules).forEach(([key, meta]) => {
    const item = document.createElement("div");
    const label = document.createElement("dt");
    const value = document.createElement("dd");
    label.textContent = meta.title;
    value.textContent = data[key] || 0;
    item.append(label, value);
    summary.appendChild(item);
  });
}

async function loadRows() {
  const query = encodeURIComponent(keyword.value.trim());
  currentRows = await requestJson(`/api/${currentModule}?keyword=${query}`);
  renderTable();
  await loadSummary();
}

function fillForm(row) {
  recordForm.elements.id.value = row.id;
  modules[currentModule].fields.forEach(field => {
    const control = recordForm.elements[field.name];
    if (control) {
      control.value = row[field.name] == null ? "" : row[field.name];
    }
  });
  setMessage(`正在编辑：${row.code}`);
}

function buildPayload() {
  const formData = new FormData(recordForm);
  const payload = {};
  const id = formData.get("id");
  if (id) {
    payload.id = Number(id);
  }
  modules[currentModule].fields.forEach(field => {
    const rawValue = formData.get(field.name);
    if (field.type === "number") {
      payload[field.name] = rawValue ? Number(rawValue) : null;
      return;
    }
    payload[field.name] = rawValue == null ? "" : String(rawValue).trim();
  });
  return payload;
}

function resetForm() {
  recordForm.reset();
  recordForm.elements.id.value = "";
  setMessage("");
}

async function deleteRow(id) {
  if (!confirm("确认删除这条数据吗？")) {
    return;
  }
  try {
    await requestJson(`/api/${currentModule}/${id}`, { method: "DELETE" });
    resetForm();
    await loadRows();
    setMessage("删除成功");
  } catch (error) {
    setMessage(error.message, true);
  }
}

async function switchModule(moduleName) {
  currentModule = moduleName;
  moduleTitle.textContent = modules[moduleName].title;
  keyword.value = "";
  resetForm();
  renderForm();
  document.querySelectorAll(".nav-button").forEach(button => {
    button.classList.toggle("active", button.dataset.module === moduleName);
  });
  await loadRows();
}

recordForm.addEventListener("submit", async event => {
  event.preventDefault();
  try {
    await requestJson(`/api/${currentModule}`, {
      method: "POST",
      body: JSON.stringify(buildPayload())
    });
    resetForm();
    await loadRows();
    setMessage("保存成功");
  } catch (error) {
    setMessage(error.message, true);
  }
});

document.querySelectorAll(".nav-button").forEach(button => {
  button.addEventListener("click", () => switchModule(button.dataset.module));
});
document.querySelector("#searchBtn").addEventListener("click", loadRows);
document.querySelector("#resetBtn").addEventListener("click", () => {
  keyword.value = "";
  loadRows();
});
document.querySelector("#clearBtn").addEventListener("click", resetForm);

renderForm();
loadRows().catch(error => setMessage(error.message, true));
