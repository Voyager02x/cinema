<template>

</template>


<script setup>
import { ref, onMounted } from "vue";
import { useRoute } from "vue-router";
import request from "@/utils/request.js";
import router from "@/router/index.js";
import {ElMessage} from "element-plus";

const route = useRoute();


// 保持原data结构
const id = ref(route.query.id);
const cinemaData = ref({});

// 保持原methods结构
const load = () => {
  request.get(`cinema/selectById/${id.value}`).then(res => {
    cinemaData.value = res.data;
  });
};


load()
</script>