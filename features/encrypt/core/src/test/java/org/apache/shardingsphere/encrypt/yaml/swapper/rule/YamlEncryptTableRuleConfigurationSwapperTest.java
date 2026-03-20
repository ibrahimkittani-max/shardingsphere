/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.apache.shardingsphere.encrypt.yaml.swapper.rule;

import org.apache.shardingsphere.encrypt.config.rule.EncryptColumnItemRuleConfiguration;
import org.apache.shardingsphere.encrypt.config.rule.EncryptColumnRuleConfiguration;
import org.apache.shardingsphere.encrypt.config.rule.EncryptTableRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptColumnItemRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptColumnRuleConfiguration;
import org.apache.shardingsphere.encrypt.yaml.config.rule.YamlEncryptTableRuleConfiguration;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.is;
import static org.junit.jupiter.api.Assertions.assertTrue;

class YamlEncryptTableRuleConfigurationSwapperTest {
    
    private final YamlEncryptTableRuleConfigurationSwapper swapper = new YamlEncryptTableRuleConfigurationSwapper();
    
    @Test
    void assertSwapToYamlConfigurationWithSingleColumn() {
        EncryptColumnRuleConfiguration columnConfig = new EncryptColumnRuleConfiguration("col1", new EncryptColumnItemRuleConfiguration("cipher_col1", "aes_encryptor"));
        EncryptTableRuleConfiguration data = new EncryptTableRuleConfiguration("t_order", Collections.singleton(columnConfig));
        YamlEncryptTableRuleConfiguration actual = swapper.swapToYamlConfiguration(data);
        assertThat(actual.getName(), is("t_order"));
        assertThat(actual.getColumns().size(), is(1));
        assertTrue(actual.getColumns().containsKey("col1"));
        assertThat(actual.getColumns().get("col1").getCipher().getName(), is("cipher_col1"));
    }
    
    @Test
    void assertSwapToYamlConfigurationWithMultipleColumns() {
        EncryptColumnRuleConfiguration col1 = new EncryptColumnRuleConfiguration("col1", new EncryptColumnItemRuleConfiguration("cipher_col1", "aes_encryptor"));
        EncryptColumnRuleConfiguration col2 = new EncryptColumnRuleConfiguration("col2", new EncryptColumnItemRuleConfiguration("cipher_col2", "md5_encryptor"));
        EncryptTableRuleConfiguration data = new EncryptTableRuleConfiguration("t_order", Arrays.asList(col1, col2));
        YamlEncryptTableRuleConfiguration actual = swapper.swapToYamlConfiguration(data);
        assertThat(actual.getName(), is("t_order"));
        assertThat(actual.getColumns().size(), is(2));
        assertTrue(actual.getColumns().containsKey("col1"));
        assertTrue(actual.getColumns().containsKey("col2"));
    }
    
    @Test
    void assertSwapToObjectWithSingleColumn() {
        YamlEncryptTableRuleConfiguration yamlConfig = new YamlEncryptTableRuleConfiguration();
        yamlConfig.setName("t_order");
        YamlEncryptColumnRuleConfiguration yamlColumnConfig = new YamlEncryptColumnRuleConfiguration();
        YamlEncryptColumnItemRuleConfiguration cipherConfig = new YamlEncryptColumnItemRuleConfiguration();
        cipherConfig.setName("cipher_col1");
        cipherConfig.setEncryptorName("aes_encryptor");
        yamlColumnConfig.setCipher(cipherConfig);
        yamlConfig.getColumns().put("col1", yamlColumnConfig);
        EncryptTableRuleConfiguration actual = swapper.swapToObject(yamlConfig);
        assertThat(actual.getName(), is("t_order"));
        assertThat(actual.getColumns().size(), is(1));
        EncryptColumnRuleConfiguration actualColumn = actual.getColumns().iterator().next();
        assertThat(actualColumn.getName(), is("col1"));
        assertThat(actualColumn.getCipher().getName(), is("cipher_col1"));
    }
    
    @Test
    void assertSwapToObjectWithMultipleColumns() {
        YamlEncryptTableRuleConfiguration yamlConfig = new YamlEncryptTableRuleConfiguration();
        yamlConfig.setName("t_order");
        YamlEncryptColumnRuleConfiguration yamlCol1 = new YamlEncryptColumnRuleConfiguration();
        YamlEncryptColumnItemRuleConfiguration cipher1 = new YamlEncryptColumnItemRuleConfiguration();
        cipher1.setName("cipher_col1");
        cipher1.setEncryptorName("aes_encryptor");
        yamlCol1.setCipher(cipher1);
        yamlConfig.getColumns().put("col1", yamlCol1);
        YamlEncryptColumnRuleConfiguration yamlCol2 = new YamlEncryptColumnRuleConfiguration();
        YamlEncryptColumnItemRuleConfiguration cipher2 = new YamlEncryptColumnItemRuleConfiguration();
        cipher2.setName("cipher_col2");
        cipher2.setEncryptorName("md5_encryptor");
        yamlCol2.setCipher(cipher2);
        yamlConfig.getColumns().put("col2", yamlCol2);
        EncryptTableRuleConfiguration actual = swapper.swapToObject(yamlConfig);
        assertThat(actual.getName(), is("t_order"));
        assertThat(actual.getColumns().size(), is(2));
    }
}
